.class public final synthetic Lcom/anagh/openliquid/themestudio/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/PopularThemesActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/themestudio/b;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/b;->l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/b;->l:Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/themestudio/b;->k:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-boolean v0, p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->h0:Z

    .line 9
    .line 10
    xor-int/lit8 v0, v0, 0x1

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->G(Z)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    sget v0, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->k0:I

    .line 17
    .line 18
    iget-boolean v0, p1, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->h0:Z

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;->G(Z)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 28
    .line 29
    .line 30
    const v0, 0x7f010029

    .line 31
    .line 32
    .line 33
    const v1, 0x7f010028

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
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
    .line 108
.end method
