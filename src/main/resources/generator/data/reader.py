import json
from typing import Literal, Union



Data = dict[str, dict[Literal["code", "name", "duration", "artist"], Union[str, int]]]

def get_data(path: str) -> tuple[Data, list[str]]:
    with open(path, "r") as f:
        data: Data = json.load(f)
    data_keys = data.keys()
    data_keys = list(data_keys)
    return data, data_keys
