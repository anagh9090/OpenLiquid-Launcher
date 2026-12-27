.class public final synthetic Ln3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Ln3/j;


# direct methods
.method public synthetic constructor <init>(Ln3/j;I)V
    .locals 0

    .line 1
    iput p2, p0, Ln3/e;->k:I

    iput-object p1, p0, Ln3/e;->l:Ln3/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget v0, p0, Ln3/e;->k:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ln3/e;->l:Ln3/j;

    invoke-static {v0, p1}, Ln3/j;->i0(Ln3/j;Landroid/animation/ValueAnimator;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Ln3/e;->l:Ln3/j;

    invoke-static {v0, p1}, Ln3/j;->j0(Ln3/j;Landroid/animation/ValueAnimator;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
