from .. import MUSIC_PATH, NAME_SPACE, PACK_PATH

from ..const import data, data_keys

import json



def gen_sounds():
    path: str = f"assets\\{NAME_SPACE}"
    sounds: dict = {}
    for key in data_keys:
        sounds["music_disc." + key] = {
            "subtitle": f"sound.music_disc.{NAME_SPACE}.{key}",
            "sounds": [
                f"{NAME_SPACE}:{MUSIC_PATH}/{key}"
            ]
        }
    
    
    
    with open(f"{path}\\sounds.json", "w+") as f:
        json.dump(sounds, f, indent=4)


        
