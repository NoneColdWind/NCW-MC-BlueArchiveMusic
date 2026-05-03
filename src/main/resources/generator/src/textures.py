from .. import MUSIC_PATH, NAME_SPACE, PACK_PATH, DEFAULT_TEXTURE_PATH

from ..const import data, data_keys

import shutil

def gen_item_textures():
    path: str = f"assets\\{NAME_SPACE}\\textures\\item"
    for key in data_keys:
        shutil.copy(DEFAULT_TEXTURE_PATH, f"{path}\\{key}.png")
