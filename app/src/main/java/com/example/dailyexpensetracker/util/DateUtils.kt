import java.text.SimpleDateFormat
import java.util.Locale

object DateUtils {
    fun formatDate(timestamp: Long): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(timestamp)
    }
}