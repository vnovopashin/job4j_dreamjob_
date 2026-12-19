package ru.job4j.dreamjob.repository;

import org.springframework.stereotype.Repository;
import ru.job4j.dreamjob.model.Vacancy;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class MemoryVacancyRepository implements VacancyRepository {

    private static final MemoryVacancyRepository INSTANCE = new MemoryVacancyRepository();

    private int nextId = 1;

    private final Map<Integer, Vacancy> vacancies = new HashMap<>();

    private MemoryVacancyRepository() {
        save(new Vacancy(0, "Intern Java Developer",
                "Изучает Java под руководством ментора",
                LocalDateTime.of(2026, 1, 10, 9, 0)));

        save(new Vacancy(0, "Junior Java Developer",
                "Пишет простые Java-приложения под руководством",
                LocalDateTime.of(2026, 2, 15, 10, 30)));

        save(new Vacancy(0, "Junior+ Java Developer",
                "Уверенно решает типовые задачи Java",
                LocalDateTime.of(2026, 3, 20, 11, 15)));

        save(new Vacancy(0, "Middle Java Developer",
                "Разрабатывает компоненты и проводит код-ревью",
                LocalDateTime.of(2026, 4, 5, 14, 45)));

        save(new Vacancy(0, "Middle+ Java Developer",
                "Проектирует решения и наставляет джуниоров",
                LocalDateTime.of(2026, 5, 12, 16, 20)));

        save(new Vacancy(0, "Senior Java Developer",
                "Проектирует архитектуру и наставляет команду",
                null));
    }

    public static MemoryVacancyRepository getInstance() {
        return INSTANCE;
    }

    @Override
    public Vacancy save(Vacancy vacancy) {
        vacancy.setId(nextId++);
        vacancies.put(vacancy.getId(), vacancy);
        return vacancy;
    }

    @Override
    public boolean deleteById(int id) {
        boolean result = vacancies.containsKey(id);
        if (result) {
            vacancies.remove(id);
        }
        return result;
    }

    @Override
    public boolean update(Vacancy vacancy) {
        return vacancies.computeIfPresent(vacancy.getId(),
                (id, oldVacancy) ->
                        new Vacancy(oldVacancy.getId(), vacancy.getTitle(),
                                vacancy.getDescription(), vacancy.getCreationDate())) != null;
    }

    @Override
    public Optional<Vacancy> findById(int id) {
        return Optional.ofNullable(vacancies.get(id));
    }

    @Override
    public Collection<Vacancy> findAll() {
        return vacancies.values();
    }
}
