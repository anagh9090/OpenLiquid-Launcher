.class public final synthetic Lcom/anagh/openliquid/activity/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/activity/IconChangeActivity;

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/activity/IconChangeActivity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/activity/o;->k:Lcom/anagh/openliquid/activity/IconChangeActivity;

    iput p2, p0, Lcom/anagh/openliquid/activity/o;->l:I

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/o;->k:Lcom/anagh/openliquid/activity/IconChangeActivity;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->K:Landroid/content/Context;

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/activity/o;->l:I

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    return-object v0

    .line 15
    :cond_0
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    iget-object v0, v0, Lcom/anagh/openliquid/activity/IconChangeActivity;->K:Landroid/content/Context;

    .line 20
    .line 21
    invoke-static {v1, v2, v0}, Lcom/anagh/openliquid/internal/f3;->j(Landroid/graphics/drawable/Drawable;Lcom/anagh/openliquid/internal/compat/q;Landroid/content/Context;)Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    return-object v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
