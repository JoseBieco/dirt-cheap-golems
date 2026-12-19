"""Generates the crack overlays of every golem from its Blockbench texture (needs Pillow).

Each golem has its own UV layout, so cracks are only drawn on the pixels its texture uses (alpha > 0).
Run from the project root after exporting a golem texture:  python tools/gen_cracks.py
Outputs textures/entity/cracks_<golem>_{low,high}.png.
"""
import os
import random

from PIL import Image

ENTITY = os.path.join("common", "src", "main", "resources", "assets", "dirtcheapgolems", "textures", "entity")
GOLEMS = ["dirt_golem", "sand_golem", "netherrack_golem", "end_stone_golem", "gravel_golem", "basalt_golem", "moss_golem", "cobblestone_golem", "ice_golem", "soul_sand_golem"]
CRACK = (40, 30, 25, 230)


def cracks(skin, amount, rng):
    used = {(x, y) for y in range(skin.height) for x in range(skin.width) if skin.getpixel((x, y))[3] > 0}
    out = Image.new("RGBA", skin.size)
    pixels = sorted(used)
    # Scale with the texture area actually used so bigger models crack as visibly as small ones.
    for _ in range(max(1, amount * len(used) // 1500)):
        x, y = rng.choice(pixels)
        for _ in range(rng.randint(3, 7)):  # short random-walk crack
            if (x, y) in used:
                out.putpixel((x, y), CRACK)
            x += rng.choice((-1, 0, 1))
            y += rng.choice((0, 1))
    return out


if __name__ == "__main__":
    for golem in GOLEMS:
        path = os.path.join(ENTITY, golem + ".png")
        skin = Image.open(path).convert("RGBA")
        rng = random.Random(golem)
        cracks(skin, 12, rng).save(os.path.join(ENTITY, f"cracks_{golem}_low.png"))
        cracks(skin, 40, rng).save(os.path.join(ENTITY, f"cracks_{golem}_high.png"))
    print("cracks written to", ENTITY)
