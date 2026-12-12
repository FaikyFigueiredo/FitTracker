package en.com.exercise.entity;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Exercise {
    final ExerciseTypeEnum focus;
    final String name;
}
