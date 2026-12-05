import pytest

from orderlab.csv_report import revenue_from_csv, summary_from_csv


def test_csv_revenue(tmp_path):
    csv_file = tmp_path / "orders.csv"
    csv_file.write_text(
        "price,quantity\n10000,2\n5000,3\n",
        encoding="utf-8",
    )
    assert revenue_from_csv(csv_file) == 35_000


def test_csv_empty(tmp_path):
    csv_file = tmp_path / "empty.csv"
    csv_file.write_text("price,quantity\n", encoding="utf-8")
    assert revenue_from_csv(csv_file) == 0


def test_fixture_revenue(sample_csv):
    assert revenue_from_csv(sample_csv) == 35_000


def test_csv_missing(tmp_path):
    with pytest.raises(FileNotFoundError):
        revenue_from_csv(tmp_path / "missing.csv")


def test_csv_invalid_number(tmp_path):
    csv_file = tmp_path / "invalid.csv"
    csv_file.write_text(
        "price,quantity\nwrong,2\n",
        encoding="utf-8",
    )
    with pytest.raises(ValueError):
        revenue_from_csv(csv_file)


def test_summary_normal(sample_csv):
    assert summary_from_csv(sample_csv) == {
        "count": 2,
        "revenue": 35_000,
        "average": 17_500,
        "max": 20_000,
        "min": 15_000,
    }


def test_summary_invalid_number(tmp_path):
    path = tmp_path / "invalid_summary.csv"
    path.write_text("price,quantity\ninvalid,2\n", encoding="utf-8")
    with pytest.raises(ValueError):
        summary_from_csv(path)


def test_summary_empty(tmp_path):
    path = tmp_path / "empty_summary.csv"
    path.write_text("price,quantity\n", encoding="utf-8")
    assert summary_from_csv(path) == {
        "count": 0,
        "revenue": 0,
        "average": 0,
        "max": 0,
        "min": 0,
    }
