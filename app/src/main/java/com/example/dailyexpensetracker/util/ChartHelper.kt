import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

object ChartHelper {
    fun setupPieChart(pieChart: PieChart, data: List<Any>) {
        val entries = data.mapIndexed { index, _ -> PieEntry(index.toFloat()) }
        val dataSet = PieDataSet(entries, "Label")
        pieChart.data = PieData(dataSet)
        pieChart.invalidate()
    }

    fun setupBarChart(barChart: BarChart, data: List<Any>) {
        val entries = data.mapIndexed { index, _ -> BarEntry(index.toFloat(), index.toFloat()) }
        val dataSet = BarDataSet(entries, "Label")
        barChart.data = BarData(dataSet)
        barChart.invalidate()
    }
}