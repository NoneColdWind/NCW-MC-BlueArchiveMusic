import shutil
import os

_list = os.listdir("assets\\blue_archive_music\\sounds\\music")


for i in _list:
    if i.endswith(".ogg"):
        shutil.copy(f"assets\\blue_archive_music\\sounds\\music\\{i}", f"assets\\minecraft\\sounds\\music\\blue_archive_music\\{i}")
