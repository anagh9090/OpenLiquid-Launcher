.class public final synthetic Lcom/anagh/openliquid/internal/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

.field public final synthetic m:I

.field public final synthetic n:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/internal/BlurScreenLayout;ILandroid/graphics/Bitmap;I)V
    .locals 0

    .line 1
    iput p4, p0, Lcom/anagh/openliquid/internal/s;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/s;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    iput p2, p0, Lcom/anagh/openliquid/internal/s;->m:I

    iput-object p3, p0, Lcom/anagh/openliquid/internal/s;->n:Landroid/graphics/Bitmap;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/s;->n:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/s;->m:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/internal/s;->l:Lcom/anagh/openliquid/internal/BlurScreenLayout;

    .line 6
    .line 7
    iget v3, p0, Lcom/anagh/openliquid/internal/s;->k:I

    .line 8
    .line 9
    packed-switch v3, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget-object v3, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {v2, v0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->d(Landroid/graphics/Bitmap;I)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    sget-object v3, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-virtual {v2, v0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->d(Landroid/graphics/Bitmap;I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_1
    sget-object v3, Lcom/anagh/openliquid/internal/BlurScreenLayout;->T:Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {v2, v0, v1}, Lcom/anagh/openliquid/internal/BlurScreenLayout;->d(Landroid/graphics/Bitmap;I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
.end method
