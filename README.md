# Caro Game

Desktop application choi **Co Caro (Gomoku)** voi AI, xay dung bang **Java Swing**. Du an the hien ky nang lap trinh huong doi tuong, thiet ke giao dien desktop va trien khai thuat toan tim kiem trong tri tue nhan tao.

---

## Tong quan

**Caro Game** la ung dung cho phep nguoi choi (X) dau voi AI (O) tren ban co 19x19. AI su dung thuat toan **Alpha-Beta Pruning** ket hop **Heuristic Evaluation** de chon nuoc di toi uu, can bang giua tan cong va phong thu.

| Thong tin | Chi tiet |
|-----------|----------|
| **Ngon ngu** | Java |
| **Giao dien** | Java Swing (Desktop) |
| **Thuat toan AI** | Alpha-Beta Pruning + Heuristic |
| **Phu thuoc** | Khong (chi can JDK) |
| **Nen tang** | Windows / macOS / Linux |

---

## Tinh nang

- Ban co **19x19**, thang khi tao **5 quan lien tiep** (ngang, doc, cheo)
- AI tu dong phan tich va danh sau luot nguoi choi
- Hai che do: **Nguoi danh truoc** hoac **AI danh truoc**
- Bang diem theo doi so tran thang/thua
- Tuy chinh mau sac: nen, o vuong, mau X, mau O
- Luu cau hinh tu dong vao file `file/setting.txt`
- Nut **Info** va **Introduce** mo popup gioi thieu du an va luat choi

---

## Cach choi

1. **Click 1 lan** vao o de xem truoc (highlight)
2. **Double-click** vao o trong de danh quan **X**
3. AI se tu dong danh quan **O**
4. Thang khi tao duoc 5 quan lien tiep; hoa khi ban co day

---

## Kien truc du an

Du an duoc to chuc theo mo hinh phan lop (layered architecture):

```
src/caro/
├── view/       # Giao dien Swing (App, Notification)
├── bo/         # Business logic & AI engine (CaroAI, Heuristic)
├── bean/       # Model du lieu (State, Cell, Setting, ...)
├── dao/        # Luu/doc cau hinh (SettingDao)
└── values/     # Hang so & thong diep (Value)
```

```mermaid
flowchart TB
    subgraph View
        App[App.java]
        Notification[Notification.java]
    end

    subgraph Business
        CaroAI[CaroAI.java]
        Heuristic[Heuristic.java]
    end

    subgraph Model
        State[State.java]
        Setting[Setting.java]
    end

    subgraph Data
        SettingDao[SettingDao.java]
        File[(file/setting.txt)]
    end

    App --> CaroAI
    App --> SettingDao
    CaroAI --> Heuristic
    CaroAI --> State
    SettingDao --> Setting
    SettingDao --> File
    App --> Notification
```

---

## Thuat toan AI

### 1. Alpha-Beta Pruning

AI su dung thuat toan **Minimax** voi **Alpha-Beta Pruning** de cat tia cac nhanh tim kiem khong can thiet.

- **Do sau tim kiem:** 3 lop (`MAX_DEPTH = 3`)
- **Nhanh toi da moi cap:** 8 nuoc di (`MAX_NUM_OF_HIGHEST_CELL_LIST = 8`)
- AI (Max) toi da hoa diem; User (Min) toi thieu hoa diem

### 2. Heuristic Evaluation

Ham danh gia tinh diem dua tren cac **mau quan** (pattern) tren ban co:

| Loai mau | Vi du | Trong so |
|----------|-------|----------|
| 2 quan mo | `00110` | 4 |
| 3 quan | `01110` | 8 |
| 4 quan (sap thang) | `01111` | 1000 |
| 5 quan (thang) | `11111` | 100000 |

- Quet theo **4 huong**: ngang, doc, cheo chinh, cheo phu
- Moi o trong duoc cham diem **tan cong** va **phong thu**
- Diem o bi nhan doi khi co **4 quan lien tiep**

### 3. Luong chon nuoc di

```
1. Danh gia diem tung o trong tren ban co hien tai
2. Loc ra top 8 o co diem cao nhat
3. Voi moi o candidate, chay Alpha-Beta de du doan
4. Chon ngau nhien trong cac nuoc di co diem tot nhat
```

---

## Yeu cau he thong

- **JDK 17** tro len (khuyen nghi JDK 17 hoac 21)
- Khong can cai them thu vien ben ngoai

Kiem tra Java da cai:

```bash
java -version
javac -version
```

---

## Cach chay du an

### Cach 1: Script (Windows - khuyen dung)

```bash
scripts\build.bat
scripts\run.bat
```

### Cach 2: Command line

```bash
mkdir -p out/production/carogame

javac -encoding UTF-8 -d out/production/carogame \
  src/caro/bean/*.java \
  src/caro/bo/*.java \
  src/caro/dao/*.java \
  src/caro/values/*.java \
  src/caro/view/*.java

java -cp out/production/carogame caro.view.App
```

> **Luu y:** Chay tu thu muc goc project de ung dung doc duoc `file/setting.txt` va `file/img/icon.png`.

### Cach 3: IntelliJ IDEA

1. Mo IntelliJ IDEA → **Open** → chon thu muc `Caro-Game`
2. Dat `src` lam **Sources Root**
3. Tao Run Configuration:
   - **Main class:** `caro.view.App`
   - **Working directory:** thu muc goc `Caro-Game`
4. Nhan **Run**

### Test AI (khong GUI)

```bash
java -cp out/production/carogame caro.bo.TestAI
```

---

## Cau truc thu muc

```
Caro-Game/
├── README.md
├── LICENSE
├── .gitignore
├── file/
│   ├── setting.txt
│   └── img/icon.png
├── scripts/
│   ├── build.bat
│   └── run.bat
└── src/caro/
    ├── bean/
    ├── bo/
    ├── dao/
    ├── values/
    └── view/
```

---

## Cau hinh

File `file/setting.txt` (5 dong):

```
<R>,<G>,<B>    # Mau nen
<R>,<G>,<B>    # Mau o vuong
<R>,<G>,<B>    # Mau chu X
<R>,<G>,<B>    # Mau chu O
<mode>         # 0 = nguoi truoc, 1 = AI truoc
```

Cac tham so AI trong `src/caro/values/Value.java`:

| Tham so | Mac dinh | Mo ta |
|---------|----------|-------|
| `SIZE` | 19 | Kich thuoc ban co |
| `MAX_DEPTH` | 3 | Do sau Alpha-Beta |
| `MAX_NUM_OF_HIGHEST_CELL_LIST` | 8 | So nuoc di candidate moi cap |

---

## Ky nang the hien qua du an

- **OOP & Design Patterns:** Phan lop view / business / data access
- **Swing GUI:** Event handling, custom border, color picker
- **AI / Search Algorithms:** Alpha-Beta pruning, heuristic design
- **File I/O:** Luu doc cau hinh UTF-8
- **Clean Code:** Tach module ro rang, de bao tri va mo rong

---

## Huong phat trien

- [ ] Them che do choi 2 nguoi (PvP)
- [ ] Ho tro undo/redo nuoc di
- [ ] Tang do sau tim kiem hoac dung iterative deepening
- [ ] Dong goi thanh file `.jar` de phan phoi
- [ ] Them unit test cho logic thang/thua va heuristic

---

## License

Du an phat hanh duoi giay phep [MIT](LICENSE).
