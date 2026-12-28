package ru.job4j.dreamjob.repository;

import org.springframework.stereotype.Repository;
import ru.job4j.dreamjob.model.Candidate;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class MemoryCandidateRepository implements CandidateRepository {

    private int nextId = 1;

    private final Map<Integer, Candidate> candidates = new HashMap<>();

    private MemoryCandidateRepository() {
        save(new Candidate(0, "Ivan Petrov",
                "Junior Java-разработчик, ищет первую работу",
                LocalDateTime.of(2026, 1, 12, 9, 20), 1, 0));

        save(new Candidate(0, "Anna Smirnova",
                "Middle Java-разработчик с опытом микросервисов",
                LocalDateTime.of(2026, 2, 18, 10, 45), 2, 0));

        save(new Candidate(0, "Dmitry Kuznetsov",
                "Senior Java-разработчик, эксперт по Spring",
                LocalDateTime.of(2026, 3, 22, 12, 10), 3, 0));

        save(new Candidate(0, "Elena Volkova",
                "Java-разработчик, увлечена высоконагруженными системами",
                LocalDateTime.of(2026, 4, 8, 14, 35), 1, 0));

        save(new Candidate(0, "Sergey Morozov",
                "Backend-разработчик на Java, любит чистый код",
                LocalDateTime.of(2026, 5, 14, 16, 5), 2, 0));

        save(new Candidate(0, "Olga Sokolova",
                "Java-инженер, наставник и тимлид",
                LocalDateTime.of(2026, 6, 20, 18, 40), 3, 0));
    }

    @Override
    public Candidate save(Candidate candidate) {
        candidate.setId(nextId++);
        candidates.putIfAbsent(candidate.getId(), candidate);
        return candidate;
    }

    @Override
    public boolean deleteById(int id) {
        boolean result = candidates.containsKey(id);
        if (result) {
            candidates.remove(id);
        }
        return result;
    }

    @Override
    public boolean update(Candidate candidate) {
        return candidates.computeIfPresent(candidate.getId(),
                (id, oldCandidate) ->
                        new Candidate(oldCandidate.getId(), candidate.getName(),
                                candidate.getDescription(), candidate.getCreationDate(),
                                candidate.getCityId(), candidate.getFileId())) != null;
    }

    @Override
    public Optional<Candidate> findById(int id) {
        return Optional.ofNullable(candidates.get(id));
    }

    @Override
    public Collection<Candidate> findAll() {
        return candidates.values();
    }
}
