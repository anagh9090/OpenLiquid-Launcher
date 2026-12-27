.class public final Lcom/anagh/openliquid/activity/P;
.super Lr0/n;
.source "SourceFile"


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/anagh/openliquid/activity/P;->d:I

    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/activity/P;->e:Ljava/lang/Object;

    invoke-direct {p0}, Lr0/n;-><init>()V

    return-void
.end method

.method public constructor <init>(Lh3/f;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/anagh/openliquid/activity/P;->d:I

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/activity/P;->e:Ljava/lang/Object;

    .line 2
    invoke-direct {p0}, Lr0/n;-><init>()V

    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lr0/n;->a:Z

    return-void
.end method


# virtual methods
.method public final e(I)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/activity/P;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/activity/P;->e:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lh3/f;

    .line 9
    .line 10
    iget-object v1, v0, Lh3/f;->p:Lh3/l;

    .line 11
    .line 12
    iget-object v1, v1, Lh3/l;->e:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lh3/h;

    .line 19
    .line 20
    iget p1, p1, Lh3/h;->b:I

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    if-eq p1, v1, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    if-eq p1, v2, :cond_0

    .line 27
    .line 28
    iget v1, v0, Lh3/f;->C:I

    .line 29
    .line 30
    :cond_0
    return v1

    .line 31
    :pswitch_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/P;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 34
    .line 35
    iget-object v0, v0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 36
    .line 37
    iget-boolean v1, v0, LE3/t;->u:Z

    .line 38
    .line 39
    const/4 v2, 0x1

    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-object v0, v0, LE3/t;->p:Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/2addr v0, v2

    .line 49
    if-ne p1, v0, :cond_1

    .line 50
    .line 51
    const/4 v2, 0x3

    .line 52
    :cond_1
    return v2

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method
