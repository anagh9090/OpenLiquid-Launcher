.class public final Lcom/anagh/openliquid/internal/g;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/g;->a:I

    iput-object p2, p0, Lcom/anagh/openliquid/internal/g;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/anagh/openliquid/internal/g;->c:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroidx/emoji2/text/m;Lcom/anagh/openliquid/internal/W1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Lcom/anagh/openliquid/internal/g;->a:I

    .line 2
    iput-object p1, p0, Lcom/anagh/openliquid/internal/g;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/g;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method


# virtual methods
.method public final doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, [Landroid/graphics/Bitmap;

    .line 7
    .line 8
    :try_start_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/g;->c:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Landroidx/emoji2/text/m;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroidx/emoji2/text/m;->b()Lh0/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    goto :goto_0

    .line 17
    :catch_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    return-object p1

    .line 19
    :pswitch_0
    check-cast p1, [Ljava/lang/Void;

    .line 20
    .line 21
    iget-object p1, p0, Lcom/anagh/openliquid/internal/g;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p1, Lcom/anagh/openliquid/internal/b2;

    .line 24
    .line 25
    iget p1, p1, Lcom/anagh/openliquid/internal/b2;->B:I

    .line 26
    .line 27
    iget-object v0, p0, Lcom/anagh/openliquid/internal/g;->b:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v0, Lcom/anagh/openliquid/internal/V1;

    .line 30
    .line 31
    invoke-virtual {v0, p1}, Landroid/appwidget/AppWidgetHost;->deleteAppWidgetId(I)V

    .line 32
    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    return-object p1

    .line 36
    :pswitch_1
    check-cast p1, [Ljava/lang/Void;

    .line 37
    .line 38
    iget-object p1, p0, Lcom/anagh/openliquid/internal/g;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    const/4 v1, 0x0

    .line 47
    :goto_1
    if-ge v1, v0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 54
    .line 55
    check-cast v2, Ljava/lang/Integer;

    .line 56
    .line 57
    iget-object v3, p0, Lcom/anagh/openliquid/internal/g;->c:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast v3, Landroid/appwidget/AppWidgetHost;

    .line 60
    .line 61
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-virtual {v3, v2}, Landroid/appwidget/AppWidgetHost;->deleteAppWidgetId(I)V

    .line 66
    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_0
    const/4 p1, 0x0

    .line 70
    return-object p1

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public onPostExecute(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    check-cast p1, Lh0/e;

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/g;->b:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lcom/anagh/openliquid/internal/W1;

    .line 15
    .line 16
    iget v1, v0, Lcom/anagh/openliquid/internal/W1;->a:I

    .line 17
    .line 18
    packed-switch v1, :pswitch_data_1

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lcom/anagh/openliquid/internal/W1;->b:Landroid/view/KeyEvent$Callback;

    .line 22
    .line 23
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 24
    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    iget-object p1, p1, Lh0/e;->d:Lh0/d;

    .line 28
    .line 29
    if-eqz p1, :cond_2

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    iget p1, p1, Lh0/d;->d:I

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/high16 p1, -0x1000000

    .line 37
    .line 38
    :goto_0
    iget-object v0, v0, Lcom/anagh/openliquid/internal/W1;->c:Landroid/view/View;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, v1, Lcom/anagh/openliquid/internal/a2;->s:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 44
    .line 45
    invoke-virtual {p1}, Lm/P;->getText()Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    goto :goto_2

    .line 53
    :pswitch_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/W1;->b:Landroid/view/KeyEvent$Callback;

    .line 54
    .line 55
    check-cast v1, Lcom/anagh/openliquid/internal/a2;

    .line 56
    .line 57
    iget-object v1, v1, Lcom/anagh/openliquid/internal/a2;->s:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 58
    .line 59
    invoke-virtual {v1}, Lm/P;->getText()Ljava/lang/CharSequence;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    iget-object p1, p1, Lh0/e;->d:Lh0/d;

    .line 72
    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    iget p1, p1, Lh0/d;->d:I

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    const/4 p1, 0x0

    .line 81
    :goto_1
    iget-object v0, v0, Lcom/anagh/openliquid/internal/W1;->c:Landroid/view/View;

    .line 82
    .line 83
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1}, Lm/P;->getText()Ljava/lang/CharSequence;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    :cond_2
    :goto_2
    return-void

    .line 94
    nop

    .line 95
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch

    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1
    .end packed-switch
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method
