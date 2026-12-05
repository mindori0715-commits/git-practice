from pathlib import Path

from orderlab.csv_report import summary_from_csv

summary = summary_from_csv("data/sample_orders.csv")
site = Path("site")
site.mkdir(exist_ok=True)
(site / "index.html").write_text(
    "<h1>OrderLab Report</h1>"
    f"<p>Total Orders: {summary['count']}</p>"
    f"<p>Revenue: {summary['revenue']:,} KRW</p>"
    f"<p>Average Order Value: {summary['average']:,} KRW</p>"
    f"<p>Max Order Value: {summary['max']:,} KRW</p>"
    f"<p>Min Order Value: {summary['min']:,} KRW</p>",
    encoding="utf-8",
)
