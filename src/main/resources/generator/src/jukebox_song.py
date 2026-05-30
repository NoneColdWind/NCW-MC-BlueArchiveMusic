from .. import MUSIC_PATH, NAME_SPACE, PACK_PATH

from ..const import data, data_keys

import json

def gen_jukebox_songs():
    path: str = f"data\\{NAME_SPACE}\\jukebox_song"
    for key in data_keys:
        jukebox_song: dict = {
            "comparator_output": 15,
            "description": {
                "translate": f"item.{NAME_SPACE}.{key}.desc"
            },
            "length_in_seconds": float(str(data[key]["duration"]) + ".0"),
            "sound_event": f"{NAME_SPACE}:music_disc.{key}"
        }
        with open(f"{path}\\{key}.json", "w+") as f:
            json.dump(jukebox_song, f, indent=4)
        
    