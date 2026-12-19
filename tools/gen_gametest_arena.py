"""Generates the empty (all air) GameTest arena structure (stdlib only).

Forge used to generate forge:empty9x5x9 on the fly; NeoForge and Fabric have no such thing, so the arena
is a real structure file shared by every loader.
Run from the project root:  python tools/gen_gametest_arena.py
Outputs common/src/main/resources/data/dirtcheapgolems/structure/gametest/arena.nbt.
"""
import gzip
import os
import struct

SIZE = (9, 5, 9)
DATA_VERSION = 5023  # Minecraft 26.3 (version.json world_version)
OUT = os.path.join("common", "src", "main", "resources", "data", "dirtcheapgolems", "structure", "gametest", "arena.nbt")

TAG_END, TAG_INT, TAG_STRING, TAG_LIST, TAG_COMPOUND = 0, 3, 8, 9, 10


def name(s):
    data = s.encode("utf-8")
    return struct.pack(">H", len(data)) + data


def payload(tag, value):
    if tag == TAG_INT:
        return struct.pack(">i", value)
    if tag == TAG_STRING:
        return name(value)
    if tag == TAG_LIST:
        element, items = value
        return struct.pack(">bi", element if items else TAG_END, len(items)) + b"".join(payload(element, i) for i in items)
    if tag == TAG_COMPOUND:
        return b"".join(struct.pack(">b", t) + name(k) + payload(t, v) for k, (t, v) in value.items()) + struct.pack(">b", TAG_END)
    raise ValueError(tag)


def int_list(*values):
    return TAG_LIST, (TAG_INT, list(values))


def main():
    blocks = [{"pos": int_list(x, y, z), "state": (TAG_INT, 0)}
              for x in range(SIZE[0]) for y in range(SIZE[1]) for z in range(SIZE[2])]
    root = {
        "DataVersion": (TAG_INT, DATA_VERSION),
        "size": int_list(*SIZE),
        "palette": (TAG_LIST, (TAG_COMPOUND, [{"Name": (TAG_STRING, "minecraft:air")}])),
        "blocks": (TAG_LIST, (TAG_COMPOUND, blocks)),
        "entities": (TAG_LIST, (TAG_COMPOUND, [])),
    }
    os.makedirs(os.path.dirname(OUT), exist_ok=True)
    with gzip.open(OUT, "wb") as f:
        f.write(struct.pack(">b", TAG_COMPOUND) + name("") + payload(TAG_COMPOUND, root))
    print("wrote", OUT)


if __name__ == "__main__":
    main()
