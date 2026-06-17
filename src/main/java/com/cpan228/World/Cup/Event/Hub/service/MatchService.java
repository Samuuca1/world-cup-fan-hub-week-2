package com.cpan228.World.Cup.Event.Hub.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cpan228.World.Cup.Event.Hub.model.Match;

@Service
public class MatchService {

    private List<Match> matchList = new ArrayList<>();
    private long matchId = 1;

    public MatchService(TeamService teamService) {
        Match match1 = new Match();
        match1.setHomeTeam(teamService.getTeamById(1L)); // USA
        match1.setAwayTeam(teamService.getTeamById(2L)); // Canada
        match1.setMatchTime(LocalDateTime.of(2026, 6, 11, 18, 0));
        addMatch(match1);

        Match match2 = new Match();
        match2.setHomeTeam(teamService.getTeamById(3L)); // Mexico
        match2.setAwayTeam(teamService.getTeamById(4L)); // Costa Rica
        match2.setMatchTime(LocalDateTime.of(2026, 6, 12, 20, 0));
        addMatch(match2);

        Match match3 = new Match();
        match3.setHomeTeam(teamService.getTeamById(5L)); // Panama
        match3.setAwayTeam(teamService.getTeamById(6L)); // Jamaica
        match3.setMatchTime(LocalDateTime.of(2026, 6, 13, 15, 0));
        addMatch(match3);
    }

    public void addMatch(Match match) {
        match.setId(matchId++);

        if (match.getStatus() == null || match.getStatus().isEmpty()) {
            match.setStatus("SCHEDULED");
        }

        matchList.add(match);
    }

    public List<Match> getMatchList() {
        return matchList;
    }

    public Match getMatchById(Long id) {
        if (id == null) {
            return null;
        }

        for (Match match : matchList) {
            if (match.getId().equals(id)) {
                return match;
            }
        }

        return null;
    }
}
