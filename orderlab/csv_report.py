import csv
from pathlib import Path


def revenue_from_csv(path: str | Path) -> int:
    with open(path, encoding="utf-8", newline="") as f:
        rows = csv.DictReader(f)
        return sum(int(row["price"]) * int(row["quantity"]) for row in rows)


def summary_from_csv(path: str | Path) -> dict[str, int]:
    with open(path, encoding="utf-8", newline="") as f:
        rows = csv.DictReader(f)
        amounts = [int(row["price"]) * int(row["quantity"]) for row in rows]
    count = len(amounts)
    revenue = sum(amounts)
    if count == 0:
        return {
            "count": 0,
            "revenue": 0,
            "average": 0,
            "max": 0,
            "min": 0,
        }
    return {
        "count": count,
        "revenue": revenue,
        "average": revenue // count,
        "max": max(amounts),
        "min": min(amounts),
    }
