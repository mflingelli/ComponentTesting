package de.flingelli.training;

import org.mockserver.integration.ClientAndServer;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.mockserver.model.HttpRequest.request;
import static org.mockserver.model.HttpResponse.response;

public class GitHubConnectorTest {
    private ClientAndServer mockServer;

    @BeforeClass
    public void startServer() throws IOException {
        mockServer = ClientAndServer.startClientAndServer(50080);
    }

    @AfterClass
    public void stopServer() {
        mockServer.stop();
    }

    @Test
    public void testGetUserNameInformationAgainstMock() throws IOException {
        mockServer.when(request().withMethod("GET"))
                .respond(response().withStatusCode(200)
                        .withBody(getFileContent("mflingelli.json"))
                );
        GitHubConnector connector = new GitHubConnector("http://localhost:50080/users/");
        String response = connector.getUserInformation("mflingelli");
        Assert.assertTrue(response.contains("mflingelli"));
    }

    @Test
    public void testPutUserNameInformationAgainstMock() throws IOException {
        mockServer.when(request().withMethod("PUT"))
                .respond(response().withStatusCode(200)
                        .withBody(getFileContent("hsimpson.json"))
                );
        GitHubConnector connector = new GitHubConnector("http://localhost:50080/users/");
        String response = connector.putUserInformation("hsimpson");
        Assert.assertTrue(response.contains("hsimpson"));
    }


    private String getFileContent(String fileName) throws IOException {
        return Files.readString(Path.of("src/test/resources/" + fileName));
    }

    @Test
    public void testGetUserNameInformationAgainstGitHub() throws IOException {
        GitHubConnector connector = new GitHubConnector("https://api.github.com/");
        Assert.assertTrue(connector.getUserInformation("mflingelli").contains("mflingelli"));
    }

    @Test
    public void testPostUserInformationWithBodyMatch() throws IOException {
        String payload = "{\"name\": \"Homer Simpson\", \"role\": \"Safety Inspector\"}";
        mockServer.when(
                        request()
                                .withMethod("POST")
                                .withPath("/users/hsimpson")
                                .withBody(payload)
                )
                .respond(
                        response()
                                .withStatusCode(201)
                                .withBody("{\"status\": \"success\"}")
                );

        GitHubConnector connector = new GitHubConnector("http://localhost:50080/");
        String response = connector.postUserInformation("hsimpson", payload);

        Assert.assertTrue(response.contains("success"));
    }

    @Test
    public void testGetUserWithCustomHeaderVerification() throws IOException {
        String secretToken = "my-secure-token-123";
        mockServer.when(
                        request()
                                .withMethod("GET")
                                .withPath("/users/mflingelli")
                                .withHeader("X-API-Token", secretToken)
                )
                .respond(
                        response()
                                .withStatusCode(200)
                                .withBody(getFileContent("mflingelli.json"))
                );

        GitHubConnector connector = new GitHubConnector("http://localhost:50080/");
        String response = connector.getUserWithCustomHeader("mflingelli", secretToken);

        Assert.assertTrue(response.contains("mflingelli"));
    }

    @Test
    public void testDeleteUserReturnsNoContent() throws IOException {
        mockServer.when(
                        request()
                                .withMethod("DELETE")
                                .withPath("/users/hsimpson")
                )
                .respond(
                        response()
                                .withStatusCode(204)
                );

        GitHubConnector connector = new GitHubConnector("http://localhost:50080/");
        int statusCode = connector.deleteUser("hsimpson");

        Assert.assertEquals(statusCode, 204);
    }
}