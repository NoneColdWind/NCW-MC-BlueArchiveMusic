from ..data.reader import get_data, Data
from .. import NAME_SPACE, DATA_PATH
from typing import Literal, Union
from .override_consts import menu

_c = get_data(DATA_PATH)
data: Data = _c[0]
data_keys: list[str] = _c[1]