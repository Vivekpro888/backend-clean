package mmm.demo.service;


import mmm.demo.model.CoinDTO;
import mmm.demo.response.ApiResponse;
import org.springframework.stereotype.Service;

public interface ChatBotService {
    ApiResponse getCoinDetails(String coinName);

    CoinDTO getCoinByName(String coinName);

    String simpleChat(String prompt);
}
