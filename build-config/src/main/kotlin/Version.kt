import org.gradle.api.Project

const val MAJOR = 1
const val MINOR = 3
const val PATCH = 0
const val IS_TEST = false
const val IS_SNAPSHOT = false

@Suppress("UnusedReceiverParameter")
fun Project.generateVersion(): String =
    buildString {
        append("$MAJOR.$MINOR.$PATCH")

        if (IS_TEST) {
            append("-test")
        }

        if (IS_SNAPSHOT) {
            append("-SNAPSHOT")
        }
    }