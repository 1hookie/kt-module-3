"""Download the official Gradle Wrapper and the Manrope font for this project."""

from hashlib import sha256
from pathlib import Path
from urllib.request import urlopen

ROOT = Path(__file__).resolve().parent
GRADLE = "https://raw.githubusercontent.com/gradle/gradle/v8.11.1"
GOOGLE_FONTS = "https://raw.githubusercontent.com/google/fonts/main/ofl/manrope"
GRADLE_WRAPPER_SHA256 = "2db75c40782f5e8ba1fc278a5574bab070adccb2d21ca5a6e5ed840888448046"


def install(relative_path, url, validate):
    path = ROOT / relative_path
    if path.is_file() and validate(path.read_bytes()):
        print(f"OK {relative_path}")
        return

    with urlopen(url, timeout=30) as response:
        data = response.read(2_000_001)
    if len(data) > 2_000_000 or not validate(data):
        raise ValueError(f"Unexpected contents: {relative_path}")

    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_suffix(path.suffix + ".part")
    temporary.write_bytes(data)
    temporary.replace(path)
    print(f"Downloaded {relative_path}")


if __name__ == "__main__":
    install(
        "gradle/wrapper/gradle-wrapper.jar",
        f"{GRADLE}/gradle/wrapper/gradle-wrapper.jar",
        lambda data: sha256(data).hexdigest() == GRADLE_WRAPPER_SHA256,
    )
    install(
        "licenses/manrope-OFL.txt",
        f"{GOOGLE_FONTS}/OFL.txt",
        lambda data: b"SIL OPEN FONT LICENSE" in data,
    )
    install(
        "app/src/main/res/font/manrope.ttf",
        f"{GOOGLE_FONTS}/Manrope%5Bwght%5D.ttf",
        lambda data: data.startswith(b"\x00\x01\x00\x00") and len(data) > 10_000,
    )
    (ROOT / "gradlew").chmod(0o755)
