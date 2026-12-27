.class public final Lcom/anagh/openliquid/internal/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/I2;


# instance fields
.field public final synthetic k:I

.field public final l:Lcom/anagh/openliquid/internal/p0;

.field public final synthetic m:Lcom/anagh/openliquid/internal/Folder;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/Folder;Lcom/anagh/openliquid/internal/p0;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcom/anagh/openliquid/internal/I0;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/I0;->m:Lcom/anagh/openliquid/internal/Folder;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/I0;->l:Lcom/anagh/openliquid/internal/p0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final j(Lcom/anagh/openliquid/internal/a;)V
    .locals 3

    .line 1
    iget p1, p0, Lcom/anagh/openliquid/internal/I0;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/I0;->m:Lcom/anagh/openliquid/internal/Folder;

    .line 7
    .line 8
    iget v0, p1, Lcom/anagh/openliquid/internal/Folder;->i0:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->i0()V

    .line 16
    .line 17
    .line 18
    iput v1, p1, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x1

    .line 22
    if-ne v0, v2, :cond_1

    .line 23
    .line 24
    iget-object v0, p1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->j0()V

    .line 27
    .line 28
    .line 29
    iput v1, p1, Lcom/anagh/openliquid/internal/Folder;->h0:I

    .line 30
    .line 31
    :goto_0
    iput v1, p1, Lcom/anagh/openliquid/internal/Folder;->i0:I

    .line 32
    .line 33
    new-instance v0, Lcom/anagh/openliquid/internal/I0;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/anagh/openliquid/internal/I0;->l:Lcom/anagh/openliquid/internal/p0;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-direct {v0, p1, v1, v2}, Lcom/anagh/openliquid/internal/I0;-><init>(Lcom/anagh/openliquid/internal/Folder;Lcom/anagh/openliquid/internal/p0;I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p1, Lcom/anagh/openliquid/internal/Folder;->n:Lcom/anagh/openliquid/internal/a;

    .line 42
    .line 43
    iput-object v0, p1, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 44
    .line 45
    const-wide/16 v0, 0x384

    .line 46
    .line 47
    invoke-virtual {p1, v0, v1}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void

    .line 51
    :pswitch_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/I0;->l:Lcom/anagh/openliquid/internal/p0;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/anagh/openliquid/internal/I0;->m:Lcom/anagh/openliquid/internal/Folder;

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Folder;->T(Lcom/anagh/openliquid/internal/p0;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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
