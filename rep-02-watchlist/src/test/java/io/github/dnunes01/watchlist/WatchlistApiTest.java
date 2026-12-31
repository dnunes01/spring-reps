package io.github.dnunes01.watchlist;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class WatchlistApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getMissingIdReturns404() throws Exception {
        mockMvc.perform(get("/api/v1/watchlists/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createTrimsNameReturns201() throws Exception {
        mockMvc.perform(post("/api/v1/watchlists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":" Tech Stocks","description":"Companies I am following"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Tech Stocks"));


    }

    @Test
    void getCreatedWatchlistReturns200() throws Exception {
        String location = mockMvc.perform(post("/api/v1/watchlists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Healthcare","description":"Hospitals and Pharma"}
                                """))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getHeader("Location");

        mockMvc.perform(get(location))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Healthcare"))
                .andExpect(jsonPath("$.description").value("Hospitals and Pharma"));
    }

    @Test
    void createWithTooShortNameReturns400() throws Exception {
        mockMvc.perform(post("/api/v1/watchlists")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"  A  "}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("name must be between 3 and 30 characters"));
    }
}
