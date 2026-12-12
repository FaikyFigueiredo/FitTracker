package en.com.exercise.entity;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ExerciseToDo {
    final Exercise exercise;
    final int reps, sets;
}
