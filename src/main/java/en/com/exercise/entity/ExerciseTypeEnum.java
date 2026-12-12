package en.com.exercise.entity;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ExerciseTypeEnum{

    ABS("ABS"),
    CALFS("CALFS"),
    FOREARM("FOREARMS"),
    SHOULDERS("SHOULDERS"),
    HAMSTRINGS("HAMSTRINGS"),
    GLUTES("GLUTES"),
    BACK("BACK"),
    TRICEPS("TRICEPS"),
    BICEPS("BICEPS"),
    QUADS("QUADS"),
    CHEST("CHEST");

    final String name;
}