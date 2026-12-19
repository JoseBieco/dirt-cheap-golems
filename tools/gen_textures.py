"""Generates the mod's placeholder effect texture (original procedural art, stdlib only).

Run from the project root:  python tools/gen_textures.py
Outputs into common/src/main/resources/assets/dirtcheapgolems/textures/.
Golem and golem core textures are painted in Blockbench (art/*.bbmodel); their crack overlays come from tools/gen_cracks.py.
"""
import os
import random
import struct
import zlib

ROOT = os.path.join("common", "src", "main", "resources", "assets", "dirtcheapgolems", "textures")

def write_png(path, width, height, pixels):
    """pixels: list of rows, each a list of (r, g, b, a)."""
    raw = b"".join(b"\x00" + bytes(c for px in row for c in px) for row in pixels)

    def chunk(kind, data):
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xFFFFFFFF)

    png = b"\x89PNG\r\n\x1a\n"
    png += chunk(b"IHDR", struct.pack(">IIBBBBB", width, height, 8, 6, 0, 0, 0))
    png += chunk(b"IDAT", zlib.compress(raw, 9))
    png += chunk(b"IEND", b"")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(png)


def blank(w, h):
    return [[(0, 0, 0, 0) for _ in range(w)] for _ in range(h)]


def sand_in_eyes_icon(rng):
    img = blank(18, 18)
    for y in range(18):
        for x in range(18):
            if ((x - 8.5) / 8) ** 2 + ((y - 8.5) / 4.5) ** 2 <= 1.0:
                img[y][x] = (240, 240, 230, 255)
            if (x - 8.5) ** 2 + (y - 8.5) ** 2 <= 9:
                img[y][x] = (60, 40, 20, 255)
    for _ in range(30):
        x, y = rng.randrange(18), rng.randrange(18)
        img[y][x] = (219, 207, 163, 255)
    return img


if __name__ == "__main__":
    rng = random.Random(1234)
    # Spawn eggs: see tools/gen_spawn_egg.py (one tinted template shared by all golems).
    write_png(os.path.join(ROOT, "mob_effect", "sand_in_eyes.png"), 18, 18, sand_in_eyes_icon(rng))
    print("textures written to", ROOT)
