import shutil
import os

path: str = "D:\\TRAE SOLO WORKS\\kivo_new\\new\\gen\\files"

l: list[str] = os.listdir(path)



for i in l:
    if i.endswith(".ogg"):
        if not os.path.exists("assets\\blue_archive_music\\sounds\\music\\" + i):
            shutil.copy(os.path.join(path, i), "assets\\blue_archive_music\\sounds\\music\\" + i)
