# ASCII Art

[![pipeline status](https://gitlab.fit.cvut.cz/BI-OOP/B201/asciiart/badges/master/pipeline.svg)](https://gitlab.fit.cvut.cz/BI-OOP/B201/asciiart)
[![coverage report](https://gitlab.fit.cvut.cz/BI-OOP/B201/asciiart/badges/master/coverage.svg)](https://gitlab.fit.cvut.cz/BI-OOP/B201/asciiart/commits/master)

Scala application used for converting regular images to ASCII format.

## Usage
    run --image <path> <filters> <outputs>
    
## Supported arguments
##### INPUT
- `--image <path>` (required)

##### FILTERS
- `--brightness <brightness>` (optional)
- `--flip <axis>` (optional)
- `--invert` (optional)
- `--rotate <degrees>` (optional)

##### OUTPUT
- `--output-console` (optional)
- `--output-file <path>` (optional)

>NOTE: it is required to have at least one of these

#
>### Original description
>The idea of this project is to load images, translate them into ASCII ART images, optionally apply filters, and save them. (https://courses.fit.cvut.cz/BI-OOP/projects/ASCII-art.html)
>
>### How to do it
>
>1. **Read [the instructions](https://courses.fit.cvut.cz/BI-OOP/projects/ASCII-art.html)**
>2. Play [lofi hip hop radio](https://www.youtube.com/watch?v=5qap5aO4i9A)
>3. [???](https://www.youtube.com/watch?v=ZXsQAXx_ao0)
>4. Profit
>
> -- Martin Drozdík --