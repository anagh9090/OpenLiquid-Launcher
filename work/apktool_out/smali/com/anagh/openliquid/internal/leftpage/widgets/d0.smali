.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/leftpage/widgets/e0;

.field public final synthetic l:J

.field public final synthetic m:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/e0;JLandroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/d0;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/e0;

    iput-wide p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/d0;->l:J

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/d0;->m:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/d0;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/e0;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/e0;->g:Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;

    .line 4
    .line 5
    iget-wide v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->f1:J

    .line 6
    .line 7
    iget-wide v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/d0;->l:J

    .line 8
    .line 9
    cmp-long v5, v3, v1

    .line 10
    .line 11
    if-nez v5, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->c1:Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/d0;->m:Landroid/content/Context;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->O0(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
