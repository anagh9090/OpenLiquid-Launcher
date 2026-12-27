.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:Landroidx/appcompat/widget/AppCompatEditText;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:[I

.field public final synthetic n:[Z

.field public final synthetic o:[Ljava/lang/String;

.field public final synthetic p:[Ljava/lang/String;

.field public final synthetic q:I

.field public final synthetic r:Landroid/app/Dialog;

.field public final synthetic s:LB3/l;


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/widget/AppCompatEditText;Landroid/content/Context;[I[Z[Ljava/lang/String;[Ljava/lang/String;ILandroid/app/Dialog;LB3/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->k:Landroidx/appcompat/widget/AppCompatEditText;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->l:Landroid/content/Context;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->m:[I

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->n:[Z

    iput-object p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->o:[Ljava/lang/String;

    iput-object p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->p:[Ljava/lang/String;

    iput p7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->q:I

    iput-object p8, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->r:Landroid/app/Dialog;

    iput-object p9, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->s:LB3/l;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 11

    .line 1
    const/4 p1, 0x0

    .line 2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->k:Landroidx/appcompat/widget/AppCompatEditText;

    .line 3
    .line 4
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/appcompat/widget/AppCompatEditText;->getText()Landroid/text/Editable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const-string v0, ""

    .line 24
    .line 25
    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->l:Landroid/content/Context;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    const v0, 0x7f1202b0

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    :cond_1
    move-object v4, v0

    .line 41
    new-instance v3, Lcom/anagh/openliquid/internal/leftpage/widgets/C;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->m:[I

    .line 44
    .line 45
    aget v5, v0, p1

    .line 46
    .line 47
    const/4 v1, 0x1

    .line 48
    aget v6, v0, v1

    .line 49
    .line 50
    const/4 v1, 0x2

    .line 51
    aget v7, v0, v1

    .line 52
    .line 53
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->n:[Z

    .line 54
    .line 55
    aget-boolean v8, v0, p1

    .line 56
    .line 57
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->o:[Ljava/lang/String;

    .line 58
    .line 59
    aget-object v9, v0, p1

    .line 60
    .line 61
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->p:[Ljava/lang/String;

    .line 62
    .line 63
    aget-object v10, v0, p1

    .line 64
    .line 65
    invoke-direct/range {v3 .. v10}, Lcom/anagh/openliquid/internal/leftpage/widgets/C;-><init>(Ljava/lang/String;IIIZLjava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->q:I

    .line 69
    .line 70
    if-gtz v0, :cond_2

    .line 71
    .line 72
    sget-object p1, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/D;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 76
    .line 77
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {v1, v4, v3}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    sget-object v2, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 89
    .line 90
    new-instance v4, Lcom/anagh/openliquid/internal/leftpage/widgets/B;

    .line 91
    .line 92
    invoke-direct {v4, v3, v1, v0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/B;-><init>(Ljava/lang/Object;Landroid/content/Context;II)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v4}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 96
    .line 97
    .line 98
    :goto_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->r:Landroid/app/Dialog;

    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/y;->s:LB3/l;

    .line 104
    .line 105
    invoke-virtual {p1}, LB3/l;->run()V

    .line 106
    .line 107
    .line 108
    return-void
.end method
