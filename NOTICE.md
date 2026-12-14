# Third-party notices

TBMKit is itself licensed as described in [LICENSE](LICENSE). This file
covers third-party material embedded in the library.

## Tabler Icons (TBMSymbols)

`TBMSymbols` — the `com.techbymoe.tbmkit.icons.TBMSymbols` object and the
generated icon data under
`tbmkit-icons/src/main/kotlin/com/techbymoe/tbmkit/icons/symbols/generated/`
— is built from real vector path data taken directly from
[Tabler Icons](https://github.com/tabler/tabler-icons).

```
MIT License

Copyright (c) 2020-2026 Paweł Kuna

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.
```

### What was taken, and how

Only the raw `d` path data from each icon's outline and (where it exists)
filled SVG was extracted — no other part of the Tabler Icons repository
is vendored. That data is regenerated from a local checkout of the
upstream repository by [tools/generate_tbmsymbols.py](tools/generate_tbmsymbols.py);
see that script's own docstring for exactly how to re-run it against a
newer Tabler release.

### A caveat Tabler's own MIT license doesn't cover

Several icons in Tabler's "Brand" category depict the logos of real
companies and products (Apple, GitHub, and so on). Tabler's MIT license
covers the icon *artwork* it drew; it does not, and cannot, license the
underlying trademarks those shapes represent. Using one of those glyphs
to refer to the actual brand is the same as using any other logo — it's
still subject to that brand's own trademark policy, independent of
Tabler's or TBMKit's licensing.
