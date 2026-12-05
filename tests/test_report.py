import runpy
from pathlib import Path


def test_html_report_contains_summary(tmp_path, monkeypatch):
    data_dir = tmp_path / "data"
    data_dir.mkdir()
    (data_dir / "sample_orders.csv").write_text(
        "price,quantity\n10000,2\n5000,3\n", encoding="utf-8"
    )
    monkeypatch.chdir(tmp_path)
    script = Path(__file__).resolve().parents[1] / "generate_report.py"
    runpy.run_path(str(script), run_name="__main__")
    html = (tmp_path / "site/index.html").read_text(encoding="utf-8")
    assert "Total Orders: 2" in html
    assert "Revenue: 35,000 KRW" in html
    assert "Average Order Value: 17,500 KRW" in html
    assert "Max Order Value: 20,000 KRW" in html
    assert "Min Order Value: 15,000 KRW" in html
