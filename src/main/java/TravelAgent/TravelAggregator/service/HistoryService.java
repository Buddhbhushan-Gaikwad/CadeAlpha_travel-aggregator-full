package TravelAgent.TravelAggregator.service;

import TravelAgent.TravelAggregator.entity.History;
import TravelAgent.TravelAggregator.entity.User;
import TravelAgent.TravelAggregator.repository.HistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HistoryService {

    @Autowired
    private HistoryRepository historyRepository;

    public History saveHistory(History history) {
        return historyRepository.save(history);
    }

    public List<History> getHistoryByUser(User user) {
        return historyRepository.findByUser(user);
    }
}
