import android.content.Context
import android.graphics.pdf.PdfDocument
import android.os.Environment
import com.example.dailyexpensetracker.data.model.ExpenseEntity
import java.io.File
import java.io.FileOutputStream

object PdfGenerator {
    fun generatePdf(context: Context, expenses: List<ExpenseEntity>) {
        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = document.startPage(pageInfo)
        val canvas = page.canvas

        var y = 100f
        canvas.drawText("Expense Report", 100f, y, android.graphics.Paint())
        y += 50f
        expenses.forEach { expense ->
            canvas.drawText("${expense.date}: ${expense.category} - $${expense.amount}", 100f, y, android.graphics.Paint())
            y += 30f
        }

        document.finishPage(page)

        val file = File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "expenses.pdf")
        FileOutputStream(file).use { output ->
            document.writeTo(output)
        }
        document.close()
    }
}