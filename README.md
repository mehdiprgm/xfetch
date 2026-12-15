
# Xfetch

a simple tool that runs on your pc and shows system information (like fastfetch) in browser.

## Features

You can access every part of your pc information.

- Operating system
- Desktop environment
- CPU
- GPU
- System memory
- System swap
- Last network interface
- Motherboard


## Demo

![xfetch screenshot](images/demo-light.png)
![xfetch screenshot](images/demo-dark.png)

## Run Locally

Clone the project

```bash
  git clone https://github.com/mehdiprgm/xfetch.git
```
- Use IntelliJ or your favorite ide and open project
- Build project
  <br>
- Run the project and use default system browser <br> <br>
You can also use native files in the release section.

## API Reference

#### Root Endpoint

```http
  GET /sys
```

| Parameter | Description                |
| :-------- | :------------------------- |
| `info` | Operationg system and desktop environment |
| `cpu` | CPU|
| `gpu` | GPU|
| `memory` | Memory and swap|
| `network` | Last network interface |
| `motherboard` | Motherboard|


## Authors

- [Mehdi Lavasani](https://github.com/mehdiprgm)


## 🚀 About Me
I'm a full stack developer working from home right now

