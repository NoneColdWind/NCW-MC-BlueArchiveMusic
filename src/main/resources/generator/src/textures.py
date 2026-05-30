from .. import MUSIC_PATH, NAME_SPACE, PACK_PATH, DEFAULT_TEXTURE_PATH

import os

from ..const import data, data_keys

import shutil

def gen_item_textures():
    path: str = f"assets\\{NAME_SPACE}\\textures\\item"
    for key in data_keys:
        destination: str = f"{path}\\{key}.png"
        if os.path.exists(destination):
            shutil.copy(DEFAULT_TEXTURE_PATH, destination)
