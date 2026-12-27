.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Lcom/anagh/openliquid/internal/leftpage/widgets/e0;

.field public final synthetic l:Landroid/content/Context;

.field public final synthetic m:I

.field public final synthetic n:Ljava/util/List;

.field public final synthetic o:I

.field public final synthetic p:J


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/leftpage/widgets/e0;Landroid/content/Context;ILjava/util/List;IJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/e0;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->l:Landroid/content/Context;

    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->m:I

    iput-object p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->n:Ljava/util/List;

    iput p5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->o:I

    iput-wide p6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->p:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->k:Lcom/anagh/openliquid/internal/leftpage/widgets/e0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->o:I

    .line 7
    .line 8
    add-int/lit8 v6, v1, 0x1

    .line 9
    .line 10
    sget v1, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->k1:I

    .line 11
    .line 12
    iget-object v2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/e0;->g:Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->l:Landroid/content/Context;

    .line 15
    .line 16
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->m:I

    .line 17
    .line 18
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->n:Ljava/util/List;

    .line 19
    .line 20
    iget-wide v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c0;->p:J

    .line 21
    .line 22
    invoke-virtual/range {v2 .. v8}, Lcom/anagh/openliquid/internal/leftpage/widgets/PhotoWidget;->N0(Landroid/content/Context;ILjava/util/List;IJ)V

    .line 23
    .line 24
    .line 25
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method
