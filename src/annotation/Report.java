package annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({
        ElementType.TYPE,
        ElementType.METHOD
})
@Retention(
        RetentionPolicy.SOURCE
)
public @interface Report {
    int type() default 0;

    String level() default "info";

    String value() default "";
}
