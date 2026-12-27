.class public final synthetic Lcom/anagh/openliquid/internal/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

.field public final synthetic m:I

.field public final synthetic n:Lcom/anagh/openliquid/internal/C;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILcom/anagh/openliquid/internal/C;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/v;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/v;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    iput p2, p0, Lcom/anagh/openliquid/internal/v;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/internal/v;->n:Lcom/anagh/openliquid/internal/C;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/v;->m:I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/v;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/internal/v;->n:Lcom/anagh/openliquid/internal/C;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget v4, p0, Lcom/anagh/openliquid/internal/v;->k:I

    .line 9
    .line 10
    packed-switch v4, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    sget-object v4, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-virtual {v1, v0, v3, v2, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->i(IILcom/anagh/openliquid/internal/C;Z)Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v4, v1, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 20
    .line 21
    new-instance v5, Lcom/anagh/openliquid/internal/s;

    .line 22
    .line 23
    invoke-direct {v5, v1, v0, v2, v3}, Lcom/anagh/openliquid/internal/s;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILandroid/graphics/Bitmap;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_0
    sget-object v4, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 31
    .line 32
    const/4 v4, 0x2

    .line 33
    invoke-virtual {v1, v0, v4, v2, v3}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->i(IILcom/anagh/openliquid/internal/C;Z)Landroid/graphics/Bitmap;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    iget-object v3, v1, Lcom/anagh/openliquid/internal/BlurScreenLayout;->n:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance v4, Lcom/anagh/openliquid/internal/s;

    .line 40
    .line 41
    const/4 v5, 0x1

    .line 42
    invoke-direct {v4, v1, v0, v2, v5}, Lcom/anagh/openliquid/internal/s;-><init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILandroid/graphics/Bitmap;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 50
    .line 51
    .line 52
    .line 53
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
.end method
