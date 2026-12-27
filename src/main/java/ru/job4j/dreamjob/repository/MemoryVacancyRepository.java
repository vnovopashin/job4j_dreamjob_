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

    private int nextId = 1;

    private final Map<Integer, Vacancy> vacancies = new HashMap<>();

    private MemoryVacancyRepository() {
        save(new Vacancy(0, "Intern Java Developer",
                "Изучает Java под руководством ментора",
                LocalDateTime.of(2026, 1, 10, 9, 0), false, 1, 0));

        save(new Vacancy(0, "Junior Java Developer",
                "Пишет простые Java-приложения под руководством",
                LocalDateTime.of(2026, 2, 15, 10, 30), true, 2, 0));

        save(new Vacancy(0, "Junior+ Java Developer",
                "Уверенно решает типовые задачи Java",
                LocalDateTime.of(2026, 3, 20, 11, 15), true, 3, 0));

        save(new Vacancy(0, "Middle Java Developer",
                "Разрабатывает компоненты и проводит код-ревью",
                LocalDateTime.of(2026, 4, 5, 14, 45), true, 2, 0));

        save(new Vacancy(0, "Middle+ Java Developer",
                "Проектирует решения и наставляет джуниоров",
                LocalDateTime.of(2026, 5, 12, 16, 20), true, 1, 0));

        save(new Vacancy(0, "Senior Java Developer",
                "Проектирует архитектуру и наставляет команду",
                null, true, 3, 0));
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
        return vacancies.computeIfPresent(vacancy.getId(), (id, oldVacancy) -> {
            return new Vacancy(
                    oldVacancy.getId(), vacancy.getTitle(), vacancy.getDescription(), vacancy.getCreationDate(),
                    vacancy.getVisible(), vacancy.getCityId(), vacancy.getFileId()
            );
        }) != null;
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
