.class public Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final synthetic O0:I


# instance fields
.field public A:F

.field public A0:Lm3/q;

.field public B:F

.field public B0:F

.field public final C:F

.field public C0:F

.field public final D:Landroid/graphics/Paint;

.field public D0:F

.field public final E:Landroid/graphics/Paint;

.field public E0:F

.field public final F:Landroid/graphics/Matrix;

.field public final F0:LB3/l;

.field public G:Landroid/graphics/Bitmap;

.field public G0:Z

.field public H:Landroid/graphics/BitmapShader;

.field public H0:Z

.field public I:I

.field public I0:Z

.field public J:Z

.field public J0:F

.field public K:I

.field public K0:F

.field public L:I

.field public L0:F

.field public M:Z

.field public M0:F

.field public N:Lm3/p;

.field public final N0:I

.field public O:I

.field public P:I

.field public final Q:[F

.field public R:F

.field public S:F

.field public T:F

.field public U:F

.field public V:J

.field public W:I

.field public a0:I

.field public b0:Landroid/graphics/Bitmap;

.field public c0:I

.field public d0:I

.field public e0:I

.field public f0:I

.field public g0:I

.field public h0:F

.field public i0:Z

.field public j0:F

.field public k:Lm3/m;

.field public k0:F

.field public final l:Landroid/graphics/Path;

.field public l0:I

.field public m:Lm3/e;

.field public m0:I

.field public n:Landroid/graphics/Bitmap;

.field public n0:F

.field public o:Z

.field public o0:Z

.field public final p:[I

.field public p0:LB2/c;

.field public final q:[I

.field public final q0:Z

.field public final r:[I

.field public r0:Landroid/view/ViewParent;

.field public s:F

.field public s0:Lcom/anagh/openliquid/internal/V2;

.field public t:F

.field public t0:Lcom/anagh/openliquid/internal/Hotseat;

.field public u:F

.field public u0:Landroid/view/View;

.field public v:F

.field public v0:Lcom/anagh/openliquid/internal/DragLayer;

.field public w:F

.field public w0:Landroid/view/View;

.field public x:F

.field public x0:Z

.field public y:F

.field public y0:Z

.field public z:F

.field public z0:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    .line 2
    invoke-direct/range {p0 .. p3}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    new-instance v3, Landroid/graphics/Path;

    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    iput-object v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l:Landroid/graphics/Path;

    const/4 v3, 0x0

    .line 4
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o:Z

    const/4 v4, 0x2

    .line 5
    new-array v5, v4, [I

    iput-object v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->p:[I

    .line 6
    new-array v5, v4, [I

    iput-object v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q:[I

    .line 7
    new-array v5, v4, [I

    iput-object v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r:[I

    const/high16 v5, -0x40800000    # -1.0f

    .line 8
    iput v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 9
    iput v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t:F

    const v6, 0x3e4ccccd    # 0.2f

    .line 10
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 11
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 12
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 13
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    const/high16 v6, 0x3f800000    # 1.0f

    .line 14
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y:F

    const v7, 0x3ec7ae14    # 0.39f

    .line 15
    iput v7, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    const/high16 v7, 0x42340000    # 45.0f

    .line 16
    iput v7, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    const v7, 0x4019999a    # 2.4f

    .line 17
    iput v7, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 18
    iput v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C:F

    .line 19
    new-instance v7, Landroid/graphics/Paint;

    const/4 v8, 0x1

    invoke-direct {v7, v8}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v7, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 20
    new-instance v9, Landroid/graphics/Paint;

    const/4 v10, 0x3

    invoke-direct {v9, v10}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v9, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E:Landroid/graphics/Paint;

    .line 21
    new-instance v11, Landroid/graphics/Matrix;

    invoke-direct {v11}, Landroid/graphics/Matrix;-><init>()V

    iput-object v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F:Landroid/graphics/Matrix;

    .line 22
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I:I

    .line 23
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J:Z

    const/4 v11, -0x1

    .line 24
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 25
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L:I

    .line 26
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 27
    sget-object v12, Lm3/p;->k:Lm3/p;

    iput-object v12, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 28
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O:I

    .line 29
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P:I

    const/4 v14, 0x4

    .line 30
    new-array v15, v14, [F

    fill-array-data v15, :array_0

    iput-object v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Q:[F

    const/high16 v15, 0x7fc00000    # Float.NaN

    .line 31
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 32
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 33
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 34
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    const-wide/16 v13, 0x0

    .line 35
    iput-wide v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->V:J

    .line 36
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W:I

    .line 37
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->a0:I

    const/4 v13, 0x0

    .line 38
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 39
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0:I

    .line 40
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 41
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 42
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0:I

    .line 43
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0:I

    .line 44
    iput v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->h0:F

    .line 45
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 46
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j0:F

    .line 47
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k0:F

    .line 48
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l0:I

    .line 49
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m0:I

    .line 50
    iput v5, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n0:F

    .line 51
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o0:Z

    .line 52
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q0:Z

    .line 53
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r0:Landroid/view/ViewParent;

    .line 54
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 55
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 56
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u0:Landroid/view/View;

    .line 57
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v0:Lcom/anagh/openliquid/internal/DragLayer;

    .line 58
    iput-object v13, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 59
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 60
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 61
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z0:Z

    .line 62
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 63
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 64
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D0:F

    .line 65
    iput v15, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E0:F

    .line 66
    new-instance v11, LB3/l;

    const/16 v13, 0x17

    invoke-direct {v11, v13, v1}, LB3/l;-><init>(ILjava/lang/Object;)V

    iput-object v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F0:LB3/l;

    .line 67
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 68
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 69
    iput-boolean v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    const/4 v11, 0x0

    .line 70
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 71
    iput v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 72
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 73
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 74
    instance-of v11, v1, Lcom/anagh/openliquid/internal/Hotseat;

    iput-boolean v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q0:Z

    .line 75
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getDefaultGlassEnabled()Z

    move-result v11

    iput-boolean v11, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 76
    iput v3, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N0:I

    if-eqz v0, :cond_0

    .line 77
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    if-eqz v11, :cond_0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v6

    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    :cond_0
    const v11, 0x3f4ccccd    # 0.8f

    mul-float v6, v6, v11

    .line 78
    iput v6, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    if-eqz v2, :cond_7

    if-eqz v0, :cond_7

    .line 79
    sget-object v11, Lcom/anagh/openliquid/g;->q:[I

    invoke-virtual {v0, v2, v11}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v2

    .line 80
    :try_start_0
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    invoke-virtual {v2, v3, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 81
    invoke-virtual {v2, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 82
    invoke-virtual {v2, v4, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    .line 83
    :cond_1
    :goto_0
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    const/16 v11, 0xa

    invoke-virtual {v2, v11, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 84
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    const/16 v11, 0x9

    invoke-virtual {v2, v11, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 85
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y:F

    invoke-virtual {v2, v10, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y:F

    .line 86
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    invoke-virtual {v2, v8, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    .line 87
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    const/4 v11, 0x5

    invoke-virtual {v2, v11, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    const/16 v0, 0xb

    .line 88
    invoke-virtual {v2, v0, v6}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    const/16 v0, 0x8

    .line 89
    invoke-virtual {v2, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result v6

    if-eqz v6, :cond_2

    .line 90
    invoke-virtual {v2, v0, v5}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C:F

    :cond_2
    const/4 v0, 0x6

    .line 91
    invoke-virtual {v2, v0, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    const/4 v0, 0x7

    .line 92
    invoke-virtual {v2, v0, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    if-ne v0, v8, :cond_3

    .line 93
    sget-object v0, Lm3/p;->l:Lm3/p;

    iput-object v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    :goto_1
    const/4 v0, 0x4

    goto :goto_2

    :cond_3
    if-ne v0, v4, :cond_4

    .line 94
    sget-object v0, Lm3/p;->m:Lm3/p;

    iput-object v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    goto :goto_1

    .line 95
    :cond_4
    iput-object v12, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    goto :goto_1

    .line 96
    :goto_2
    invoke-virtual {v2, v0, v3}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result v0

    if-ne v0, v8, :cond_5

    .line 97
    iput v8, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N0:I

    goto :goto_3

    :cond_5
    if-ne v0, v4, :cond_6

    .line 98
    iput v4, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N0:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 99
    :cond_6
    :goto_3
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_5

    :goto_4
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 100
    throw v0

    .line 101
    :cond_7
    :goto_5
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 102
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    .line 103
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 104
    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 105
    iget-boolean v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    if-nez v0, :cond_9

    .line 106
    sget v0, Lw3/P;->c:F

    .line 107
    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 108
    sget-object v0, Lw3/P;->b:Lw3/O;

    iget v0, v0, Lw3/O;->k:I

    if-ltz v0, :cond_8

    .line 109
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    invoke-static {v0}, Lw3/P;->a(F)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 110
    :cond_8
    sget-object v0, Lw3/P;->b:Lw3/O;

    iget v0, v0, Lw3/O;->l:I

    if-ltz v0, :cond_9

    .line 111
    iget v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    invoke-static {v0}, Lw3/P;->b(F)F

    move-result v0

    iput v0, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 112
    :cond_9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W()Z

    move-result v0

    xor-int/2addr v0, v8

    invoke-virtual {v1, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 113
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iget v2, v1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N0:I

    invoke-virtual {v1, v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x(Landroid/content/Context;I)V

    return-void

    :array_0
    .array-data 4
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
    .end array-data
.end method

.method public static F(Landroid/view/View;)Z
    .locals 3

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getScaleX()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    sub-float/2addr v0, v1

    .line 10
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const v2, 0x3a83126f    # 0.001f

    .line 15
    .line 16
    .line 17
    cmpg-float v0, v0, v2

    .line 18
    .line 19
    if-gtz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getScaleY()F

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    sub-float/2addr p0, v1

    .line 26
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    cmpg-float p0, p0, v2

    .line 31
    .line 32
    if-gtz p0, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p0, 0x0

    .line 36
    return p0

    .line 37
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 38
    return p0
    .line 39
.end method

.method public static J(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    move-object v0, p0

    .line 9
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 12
    .line 13
    .line 14
    :cond_1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast p0, Landroid/view/ViewGroup;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-ge v1, v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    :goto_1
    return-void
    .line 38
    .line 39
.end method

.method public static e0(Landroid/view/View;F)V
    .locals 9

    .line 1
    if-eqz p0, :cond_4

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    instance-of v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 11
    .line 12
    if-eqz v0, :cond_3

    .line 13
    .line 14
    move-object v0, p0

    .line 15
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 16
    .line 17
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getAlpha()F

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const v2, 0x3c23d70a    # 0.01f

    .line 43
    .line 44
    .line 45
    cmpg-float v1, v1, v2

    .line 46
    .line 47
    if-gtz v1, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iput p1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 51
    .line 52
    iget-object v2, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 53
    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    iget v4, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 61
    .line 62
    iget v5, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 63
    .line 64
    iget v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y:F

    .line 65
    .line 66
    iget v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    .line 67
    .line 68
    iget v8, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 69
    .line 70
    invoke-interface/range {v2 .. v8}, Lm3/m;->b(FFFFFF)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 74
    .line 75
    .line 76
    :cond_3
    :goto_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    check-cast p0, Landroid/view/ViewGroup;

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    const/4 v1, 0x0

    .line 87
    :goto_1
    if-ge v1, v0, :cond_4

    .line 88
    .line 89
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-static {v2, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0(Landroid/view/View;F)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 v1, v1, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    :goto_2
    return-void
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method private getActiveBackdropBitmap()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lm3/e;->a:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method private getActiveContainer()Landroid/view/ViewGroup;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    :cond_0
    return-object v1
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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


# virtual methods
.method public final B()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    return v1

    .line 14
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 15
    .line 16
    if-nez v0, :cond_3

    .line 17
    .line 18
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 19
    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    return v1

    .line 24
    :cond_3
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final C()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v2, 0x1

    .line 12
    if-eq v0, v2, :cond_2

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    if-ne v0, v3, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    return v1

    .line 19
    :cond_2
    :goto_0
    return v2
    .line 20
    .line 21
    .line 22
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

.method public E()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L:I

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    if-ltz v0, :cond_1

    .line 11
    .line 12
    return v2

    .line 13
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 18
    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    return v1

    .line 22
    :cond_2
    instance-of v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 23
    .line 24
    if-nez v0, :cond_3

    .line 25
    .line 26
    instance-of v0, p0, Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 27
    .line 28
    if-nez v0, :cond_3

    .line 29
    .line 30
    instance-of v0, p0, Lcom/anagh/openliquid/internal/util/EditWidgetButton;

    .line 31
    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    return v1
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
.end method

.method public final G()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_2

    .line 14
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iget v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 23
    .line 24
    if-ne v0, v2, :cond_2

    .line 25
    .line 26
    iget v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 27
    .line 28
    if-eq v1, v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v2, 0x0

    .line 32
    goto :goto_1

    .line 33
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 34
    :goto_1
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 35
    .line 36
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 37
    .line 38
    iget v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C:F

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    cmpl-float v3, v3, v4

    .line 42
    .line 43
    if-ltz v3, :cond_3

    .line 44
    .line 45
    if-eqz v2, :cond_3

    .line 46
    .line 47
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    int-to-float v3, v3

    .line 52
    cmpl-float v4, v3, v4

    .line 53
    .line 54
    if-lez v4, :cond_3

    .line 55
    .line 56
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C:F

    .line 57
    .line 58
    mul-float v3, v3, v4

    .line 59
    .line 60
    iput v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 61
    .line 62
    iget-object v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 63
    .line 64
    if-eqz v4, :cond_3

    .line 65
    .line 66
    invoke-interface {v4, v3}, Lm3/m;->k(F)V

    .line 67
    .line 68
    .line 69
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 73
    .line 74
    .line 75
    move-result v3

    .line 76
    if-eqz v3, :cond_5

    .line 77
    .line 78
    iget-object v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 79
    .line 80
    if-eqz v3, :cond_4

    .line 81
    .line 82
    if-eqz v2, :cond_4

    .line 83
    .line 84
    invoke-interface {v3, v0, v1}, Lm3/m;->h(II)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 88
    .line 89
    .line 90
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 91
    .line 92
    .line 93
    :cond_5
    :goto_2
    return-void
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

.method public H()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    instance-of v1, v0, Lm3/y;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, Lm3/y;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lm3/e;->c()Lm3/x;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lm3/y;->A(Lm3/x;)V

    .line 18
    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    iput-boolean v1, v0, Lm3/y;->d:Z

    .line 22
    .line 23
    iput-boolean v1, v0, Lm3/y;->y0:Z

    .line 24
    .line 25
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 26
    .line 27
    iput v1, v0, Lm3/y;->n0:F

    .line 28
    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_2

    .line 48
    .line 49
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 50
    .line 51
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    return-void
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

.method public final I()V
    .locals 11

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v0, :cond_b

    .line 10
    .line 11
    if-gtz v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_3

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 16
    .line 17
    .line 18
    move-result v7

    .line 19
    iget-object v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x1

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v2}, Lm3/q;->G()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v2, 0x0

    .line 34
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 35
    .line 36
    instance-of v3, v3, Lm3/b;

    .line 37
    .line 38
    if-eqz v3, :cond_2

    .line 39
    .line 40
    if-nez v2, :cond_3

    .line 41
    .line 42
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 43
    .line 44
    if-nez v3, :cond_3

    .line 45
    .line 46
    const/high16 v3, 0x3f000000    # 0.5f

    .line 47
    .line 48
    cmpg-float v3, v7, v3

    .line 49
    .line 50
    if-lez v3, :cond_3

    .line 51
    .line 52
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    int-to-float v3, v3

    .line 57
    const v4, 0x3efd70a4    # 0.495f

    .line 58
    .line 59
    .line 60
    mul-float v3, v3, v4

    .line 61
    .line 62
    cmpl-float v3, v7, v3

    .line 63
    .line 64
    if-gez v3, :cond_3

    .line 65
    .line 66
    :cond_2
    if-nez v2, :cond_4

    .line 67
    .line 68
    iget-object v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 69
    .line 70
    instance-of v2, v2, Lm3/y;

    .line 71
    .line 72
    if-eqz v2, :cond_4

    .line 73
    .line 74
    :cond_3
    const/4 v2, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    const/4 v2, 0x0

    .line 77
    :goto_1
    iget v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0:I

    .line 78
    .line 79
    if-ne v0, v3, :cond_5

    .line 80
    .line 81
    iget v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0:I

    .line 82
    .line 83
    if-ne v1, v3, :cond_5

    .line 84
    .line 85
    iget v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->h0:F

    .line 86
    .line 87
    cmpl-float v3, v7, v3

    .line 88
    .line 89
    if-nez v3, :cond_5

    .line 90
    .line 91
    if-nez v2, :cond_7

    .line 92
    .line 93
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 94
    .line 95
    if-eqz v3, :cond_7

    .line 96
    .line 97
    :cond_5
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0:I

    .line 98
    .line 99
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0:I

    .line 100
    .line 101
    iput v7, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->h0:F

    .line 102
    .line 103
    if-eqz v2, :cond_6

    .line 104
    .line 105
    iput-boolean v10, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_6
    iget-object v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l:Landroid/graphics/Path;

    .line 109
    .line 110
    int-to-float v5, v0

    .line 111
    int-to-float v6, v1

    .line 112
    const/4 v3, 0x0

    .line 113
    const/4 v4, 0x0

    .line 114
    move v8, v7

    .line 115
    invoke-static/range {v2 .. v8}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 116
    .line 117
    .line 118
    iput-boolean v9, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 119
    .line 120
    :cond_7
    :goto_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 125
    .line 126
    .line 127
    move-result v3

    .line 128
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z()Z

    .line 129
    .line 130
    .line 131
    move-result v4

    .line 132
    if-eqz v4, :cond_a

    .line 133
    .line 134
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o0:Z

    .line 135
    .line 136
    if-eqz v4, :cond_8

    .line 137
    .line 138
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j0:F

    .line 139
    .line 140
    cmpl-float v4, v2, v4

    .line 141
    .line 142
    if-nez v4, :cond_8

    .line 143
    .line 144
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k0:F

    .line 145
    .line 146
    cmpl-float v4, v3, v4

    .line 147
    .line 148
    if-nez v4, :cond_8

    .line 149
    .line 150
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l0:I

    .line 151
    .line 152
    if-ne v0, v4, :cond_8

    .line 153
    .line 154
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m0:I

    .line 155
    .line 156
    if-ne v1, v4, :cond_8

    .line 157
    .line 158
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n0:F

    .line 159
    .line 160
    cmpl-float v4, v7, v4

    .line 161
    .line 162
    if-eqz v4, :cond_b

    .line 163
    .line 164
    :cond_8
    iput-boolean v10, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o0:Z

    .line 165
    .line 166
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j0:F

    .line 167
    .line 168
    iput v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k0:F

    .line 169
    .line 170
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l0:I

    .line 171
    .line 172
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m0:I

    .line 173
    .line 174
    iput v7, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n0:F

    .line 175
    .line 176
    invoke-virtual {p0, v10}, Landroid/view/View;->setClipToOutline(Z)V

    .line 177
    .line 178
    .line 179
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->p0:LB2/c;

    .line 180
    .line 181
    if-nez v0, :cond_9

    .line 182
    .line 183
    new-instance v0, LB2/c;

    .line 184
    .line 185
    const/4 v1, 0x4

    .line 186
    invoke-direct {v0, v1, p0}, LB2/c;-><init>(ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->p0:LB2/c;

    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :cond_9
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :cond_a
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o0:Z

    .line 200
    .line 201
    if-eqz v0, :cond_b

    .line 202
    .line 203
    iput-boolean v9, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o0:Z

    .line 204
    .line 205
    invoke-virtual {p0, v9}, Landroid/view/View;->setClipToOutline(Z)V

    .line 206
    .line 207
    .line 208
    :cond_b
    :goto_3
    return-void
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public final K()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r0:Landroid/view/ViewParent;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 11
    .line 12
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u0:Landroid/view/View;

    .line 13
    .line 14
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v0:Lcom/anagh/openliquid/internal/DragLayer;

    .line 15
    .line 16
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 17
    .line 18
    :goto_0
    instance-of v1, v0, Landroid/view/View;

    .line 19
    .line 20
    if-eqz v1, :cond_7

    .line 21
    .line 22
    check-cast v0, Landroid/view/View;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 25
    .line 26
    if-nez v1, :cond_0

    .line 27
    .line 28
    instance-of v1, v0, Lcom/anagh/openliquid/internal/V2;

    .line 29
    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    move-object v1, v0

    .line 33
    check-cast v1, Lcom/anagh/openliquid/internal/V2;

    .line 34
    .line 35
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 36
    .line 37
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    instance-of v1, v0, Lcom/anagh/openliquid/internal/Hotseat;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    move-object v1, v0

    .line 46
    check-cast v1, Lcom/anagh/openliquid/internal/Hotseat;

    .line 47
    .line 48
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 49
    .line 50
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u0:Landroid/view/View;

    .line 51
    .line 52
    if-nez v1, :cond_3

    .line 53
    .line 54
    instance-of v1, v0, Lcom/anagh/openliquid/internal/a2;

    .line 55
    .line 56
    if-nez v1, :cond_2

    .line 57
    .line 58
    instance-of v1, v0, Lcom/anagh/openliquid/internal/Folder;

    .line 59
    .line 60
    if-nez v1, :cond_2

    .line 61
    .line 62
    instance-of v1, v0, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 63
    .line 64
    if-nez v1, :cond_2

    .line 65
    .line 66
    instance-of v1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 67
    .line 68
    if-nez v1, :cond_2

    .line 69
    .line 70
    instance-of v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 71
    .line 72
    if-eqz v1, :cond_3

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    instance-of v1, v1, Lcom/anagh/openliquid/internal/Folder;

    .line 79
    .line 80
    if-eqz v1, :cond_3

    .line 81
    .line 82
    :cond_2
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u0:Landroid/view/View;

    .line 83
    .line 84
    :cond_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v0:Lcom/anagh/openliquid/internal/DragLayer;

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    instance-of v1, v0, Lcom/anagh/openliquid/internal/DragLayer;

    .line 89
    .line 90
    if-eqz v1, :cond_4

    .line 91
    .line 92
    move-object v1, v0

    .line 93
    check-cast v1, Lcom/anagh/openliquid/internal/DragLayer;

    .line 94
    .line 95
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v0:Lcom/anagh/openliquid/internal/DragLayer;

    .line 96
    .line 97
    :cond_4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 98
    .line 99
    if-nez v1, :cond_6

    .line 100
    .line 101
    instance-of v1, v0, Lcom/anagh/openliquid/internal/a2;

    .line 102
    .line 103
    if-nez v1, :cond_5

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    instance-of v1, v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 110
    .line 111
    if-eqz v1, :cond_6

    .line 112
    .line 113
    :cond_5
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 114
    .line 115
    :cond_6
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    goto :goto_0

    .line 120
    :cond_7
    return-void
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public final L()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sget v0, Lw3/P;->c:F

    .line 11
    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 13
    .line 14
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 15
    .line 16
    invoke-static {v0}, Lw3/P;->a(F)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 21
    .line 22
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    .line 23
    .line 24
    invoke-static {v0}, Lw3/P;->b(F)F

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 29
    .line 30
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 41
    .line 42
    .line 43
    return-void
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
.end method

.method public M()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lm3/e;->g(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 10
    .line 11
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o:Z

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    .line 28
    .line 29
    .line 30
    :cond_1
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o:Z

    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-interface {v0}, Lm3/m;->c()V

    .line 40
    .line 41
    .line 42
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 43
    .line 44
    :cond_2
    return-void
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
.end method

.method public final N()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_1
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 17
    .line 18
    iget v0, v0, Lw3/O;->j:I

    .line 19
    .line 20
    return v0
    .line 21
    .line 22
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

.method public final O()I
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return v0

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    return v1

    .line 12
    :cond_1
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 13
    .line 14
    iget v2, v0, Lw3/O;->o:I

    .line 15
    .line 16
    if-gtz v2, :cond_2

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 20
    .line 21
    if-eqz v3, :cond_4

    .line 22
    .line 23
    iget v3, v0, Lw3/O;->j:I

    .line 24
    .line 25
    if-eqz v3, :cond_3

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_3
    iget v0, v0, Lw3/O;->n:I

    .line 29
    .line 30
    invoke-static {v0, v2}, Lw3/P;->d(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    return v0

    .line 35
    :cond_4
    :goto_0
    return v1
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
.end method

.method public final P(FF[F)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r0:Landroid/view/ViewParent;

    .line 8
    .line 9
    if-eq v1, v2, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K()V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getRotation()F

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x3

    .line 24
    const/4 v4, 0x2

    .line 25
    const/4 v5, 0x1

    .line 26
    const/4 v6, 0x0

    .line 27
    iget-object v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->p:[I

    .line 28
    .line 29
    const/high16 v8, 0x3f800000    # 1.0f

    .line 30
    .line 31
    const v9, 0x3a83126f    # 0.001f

    .line 32
    .line 33
    .line 34
    cmpg-float v1, v1, v9

    .line 35
    .line 36
    if-gtz v1, :cond_5

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    sub-float/2addr v1, v8

    .line 43
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    cmpg-float v1, v1, v9

    .line 48
    .line 49
    if-gtz v1, :cond_5

    .line 50
    .line 51
    invoke-virtual {v0}, Landroid/view/View;->getScaleY()F

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    sub-float/2addr v1, v8

    .line 56
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    cmpg-float v1, v1, v9

    .line 61
    .line 62
    if-gtz v1, :cond_5

    .line 63
    .line 64
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q0:Z

    .line 65
    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    move-object v1, v0

    .line 69
    check-cast v1, Lcom/anagh/openliquid/internal/Hotseat;

    .line 70
    .line 71
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 72
    .line 73
    if-nez v1, :cond_5

    .line 74
    .line 75
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 76
    .line 77
    if-eqz v1, :cond_2

    .line 78
    .line 79
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 80
    .line 81
    if-nez v1, :cond_5

    .line 82
    .line 83
    :cond_2
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 84
    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 88
    .line 89
    if-nez v1, :cond_5

    .line 90
    .line 91
    :cond_3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 92
    .line 93
    if-eqz v1, :cond_4

    .line 94
    .line 95
    invoke-virtual {v1}, Landroid/view/View;->getRotation()F

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    cmpg-float v1, v1, v9

    .line 104
    .line 105
    if-gtz v1, :cond_5

    .line 106
    .line 107
    :cond_4
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u0:Landroid/view/View;

    .line 108
    .line 109
    invoke-static {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F(Landroid/view/View;)Z

    .line 110
    .line 111
    .line 112
    move-result v1

    .line 113
    if-eqz v1, :cond_5

    .line 114
    .line 115
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v0:Lcom/anagh/openliquid/internal/DragLayer;

    .line 116
    .line 117
    invoke-static {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F(Landroid/view/View;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_5

    .line 122
    .line 123
    invoke-virtual {v0, v7}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 124
    .line 125
    .line 126
    aget v1, v7, v6

    .line 127
    .line 128
    int-to-float v1, v1

    .line 129
    add-float v1, v1, p1

    .line 130
    .line 131
    aput v1, p3, v6

    .line 132
    .line 133
    aget v1, v7, v5

    .line 134
    .line 135
    int-to-float v1, v1

    .line 136
    add-float v1, v1, p2

    .line 137
    .line 138
    aput v1, p3, v5

    .line 139
    .line 140
    aput v8, p3, v4

    .line 141
    .line 142
    aput v2, p3, v3

    .line 143
    .line 144
    return-void

    .line 145
    :cond_5
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q0:Z

    .line 146
    .line 147
    if-eqz v1, :cond_6

    .line 148
    .line 149
    move-object v1, v0

    .line 150
    check-cast v1, Lcom/anagh/openliquid/internal/Hotseat;

    .line 151
    .line 152
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 153
    .line 154
    if-eqz v1, :cond_6

    .line 155
    .line 156
    const/4 v1, 0x1

    .line 157
    goto :goto_0

    .line 158
    :cond_6
    const/4 v1, 0x0

    .line 159
    :goto_0
    move/from16 v11, p1

    .line 160
    .line 161
    move/from16 v12, p2

    .line 162
    .line 163
    move-object v10, v0

    .line 164
    const/4 v13, 0x0

    .line 165
    const/4 v14, 0x0

    .line 166
    :goto_1
    invoke-virtual {v10}, Landroid/view/View;->getRotation()F

    .line 167
    .line 168
    .line 169
    move-result v15

    .line 170
    invoke-static {v15}, Ljava/lang/Math;->abs(F)F

    .line 171
    .line 172
    .line 173
    move-result v16

    .line 174
    const-wide v17, 0x3f91df46a2529d39L    # 0.017453292519943295

    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    cmpl-float v16, v16, v9

    .line 180
    .line 181
    if-lez v16, :cond_7

    .line 182
    .line 183
    const/16 v16, 0x0

    .line 184
    .line 185
    const/16 v19, 0x3

    .line 186
    .line 187
    float-to-double v2, v15

    .line 188
    mul-double v2, v2, v17

    .line 189
    .line 190
    const/16 v20, 0x2

    .line 191
    .line 192
    const/16 v21, 0x1

    .line 193
    .line 194
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 195
    .line 196
    .line 197
    move-result-wide v4

    .line 198
    double-to-float v4, v4

    .line 199
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 200
    .line 201
    .line 202
    move-result-wide v2

    .line 203
    double-to-float v2, v2

    .line 204
    invoke-virtual {v10}, Landroid/view/View;->getPivotX()F

    .line 205
    .line 206
    .line 207
    move-result v3

    .line 208
    invoke-virtual {v10}, Landroid/view/View;->getPivotY()F

    .line 209
    .line 210
    .line 211
    move-result v5

    .line 212
    sub-float/2addr v11, v3

    .line 213
    sub-float/2addr v12, v5

    .line 214
    mul-float v22, v11, v4

    .line 215
    .line 216
    add-float v22, v22, v3

    .line 217
    .line 218
    mul-float v3, v12, v2

    .line 219
    .line 220
    sub-float v3, v22, v3

    .line 221
    .line 222
    mul-float v11, v11, v2

    .line 223
    .line 224
    add-float/2addr v11, v5

    .line 225
    mul-float v12, v12, v4

    .line 226
    .line 227
    add-float/2addr v12, v11

    .line 228
    add-float/2addr v13, v15

    .line 229
    move v11, v3

    .line 230
    goto :goto_2

    .line 231
    :cond_7
    const/16 v16, 0x0

    .line 232
    .line 233
    const/16 v19, 0x3

    .line 234
    .line 235
    const/16 v20, 0x2

    .line 236
    .line 237
    const/16 v21, 0x1

    .line 238
    .line 239
    :goto_2
    invoke-virtual {v10}, Landroid/view/View;->getScaleX()F

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    invoke-virtual {v10}, Landroid/view/View;->getScaleY()F

    .line 244
    .line 245
    .line 246
    move-result v3

    .line 247
    sub-float/2addr v2, v8

    .line 248
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 249
    .line 250
    .line 251
    move-result v2

    .line 252
    cmpl-float v2, v2, v9

    .line 253
    .line 254
    if-gtz v2, :cond_8

    .line 255
    .line 256
    sub-float/2addr v3, v8

    .line 257
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 258
    .line 259
    .line 260
    move-result v2

    .line 261
    cmpl-float v2, v2, v9

    .line 262
    .line 263
    if-lez v2, :cond_b

    .line 264
    .line 265
    :cond_8
    if-eq v10, v0, :cond_a

    .line 266
    .line 267
    instance-of v2, v10, Lcom/anagh/openliquid/internal/a2;

    .line 268
    .line 269
    if-nez v2, :cond_a

    .line 270
    .line 271
    instance-of v2, v10, Lcom/anagh/openliquid/internal/DragLayer;

    .line 272
    .line 273
    if-nez v2, :cond_a

    .line 274
    .line 275
    instance-of v2, v10, Lcom/anagh/openliquid/internal/Folder;

    .line 276
    .line 277
    if-nez v2, :cond_a

    .line 278
    .line 279
    instance-of v2, v10, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 280
    .line 281
    if-nez v2, :cond_a

    .line 282
    .line 283
    instance-of v2, v10, Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 284
    .line 285
    if-nez v2, :cond_a

    .line 286
    .line 287
    instance-of v2, v10, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 288
    .line 289
    if-eqz v2, :cond_9

    .line 290
    .line 291
    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 292
    .line 293
    .line 294
    move-result-object v2

    .line 295
    instance-of v2, v2, Lcom/anagh/openliquid/internal/Folder;

    .line 296
    .line 297
    if-eqz v2, :cond_9

    .line 298
    .line 299
    goto :goto_3

    .line 300
    :cond_9
    const/4 v14, 0x1

    .line 301
    goto :goto_4

    .line 302
    :cond_a
    :goto_3
    const/4 v1, 0x1

    .line 303
    :cond_b
    :goto_4
    if-eq v10, v0, :cond_e

    .line 304
    .line 305
    iget-object v2, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 306
    .line 307
    if-ne v10, v2, :cond_c

    .line 308
    .line 309
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 310
    .line 311
    if-eqz v2, :cond_c

    .line 312
    .line 313
    :goto_5
    const/4 v1, 0x1

    .line 314
    goto :goto_6

    .line 315
    :cond_c
    iget-object v2, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 316
    .line 317
    if-ne v10, v2, :cond_d

    .line 318
    .line 319
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 320
    .line 321
    if-eqz v2, :cond_d

    .line 322
    .line 323
    goto :goto_5

    .line 324
    :cond_d
    instance-of v2, v10, Lcom/anagh/openliquid/internal/Hotseat;

    .line 325
    .line 326
    if-eqz v2, :cond_e

    .line 327
    .line 328
    move-object v2, v10

    .line 329
    check-cast v2, Lcom/anagh/openliquid/internal/Hotseat;

    .line 330
    .line 331
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 332
    .line 333
    if-eqz v2, :cond_e

    .line 334
    .line 335
    goto :goto_5

    .line 336
    :cond_e
    :goto_6
    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    instance-of v3, v2, Landroid/view/View;

    .line 341
    .line 342
    if-eqz v3, :cond_13

    .line 343
    .line 344
    check-cast v2, Landroid/view/View;

    .line 345
    .line 346
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 347
    .line 348
    .line 349
    move-result v3

    .line 350
    invoke-virtual {v2}, Landroid/view/View;->getScrollX()I

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    sub-int/2addr v3, v4

    .line 355
    int-to-float v3, v3

    .line 356
    add-float/2addr v11, v3

    .line 357
    invoke-virtual {v10}, Landroid/view/View;->getTop()I

    .line 358
    .line 359
    .line 360
    move-result v3

    .line 361
    invoke-virtual {v2}, Landroid/view/View;->getScrollY()I

    .line 362
    .line 363
    .line 364
    move-result v4

    .line 365
    sub-int/2addr v3, v4

    .line 366
    int-to-float v3, v3

    .line 367
    add-float/2addr v12, v3

    .line 368
    iget-object v3, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 369
    .line 370
    if-ne v2, v3, :cond_f

    .line 371
    .line 372
    iget-boolean v3, v3, Lcom/anagh/openliquid/internal/V2;->w:Z

    .line 373
    .line 374
    if-eqz v3, :cond_f

    .line 375
    .line 376
    const/4 v3, 0x1

    .line 377
    goto :goto_7

    .line 378
    :cond_f
    const/4 v3, 0x0

    .line 379
    :goto_7
    if-ne v10, v0, :cond_10

    .line 380
    .line 381
    iget-boolean v4, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q0:Z

    .line 382
    .line 383
    if-eqz v4, :cond_10

    .line 384
    .line 385
    move-object v4, v10

    .line 386
    check-cast v4, Lcom/anagh/openliquid/internal/Hotseat;

    .line 387
    .line 388
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 389
    .line 390
    if-eqz v4, :cond_10

    .line 391
    .line 392
    const/4 v4, 0x1

    .line 393
    goto :goto_8

    .line 394
    :cond_10
    const/4 v4, 0x0

    .line 395
    :goto_8
    if-nez v3, :cond_12

    .line 396
    .line 397
    invoke-virtual {v10}, Landroid/view/View;->getTranslationX()F

    .line 398
    .line 399
    .line 400
    move-result v3

    .line 401
    add-float/2addr v3, v11

    .line 402
    if-nez v4, :cond_11

    .line 403
    .line 404
    invoke-virtual {v10}, Landroid/view/View;->getTranslationY()F

    .line 405
    .line 406
    .line 407
    move-result v4

    .line 408
    add-float/2addr v4, v12

    .line 409
    move v11, v3

    .line 410
    move v12, v4

    .line 411
    goto :goto_9

    .line 412
    :cond_11
    move v11, v3

    .line 413
    :cond_12
    :goto_9
    move-object v10, v2

    .line 414
    const/4 v2, 0x0

    .line 415
    const/4 v3, 0x3

    .line 416
    const/4 v4, 0x2

    .line 417
    const/4 v5, 0x1

    .line 418
    goto/16 :goto_1

    .line 419
    .line 420
    :cond_13
    if-nez v1, :cond_14

    .line 421
    .line 422
    if-eqz v14, :cond_14

    .line 423
    .line 424
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 425
    .line 426
    .line 427
    move-result v2

    .line 428
    cmpg-float v2, v2, v9

    .line 429
    .line 430
    if-gtz v2, :cond_14

    .line 431
    .line 432
    invoke-virtual {v0, v7}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 433
    .line 434
    .line 435
    aget v1, v7, v6

    .line 436
    .line 437
    int-to-float v1, v1

    .line 438
    add-float v1, v1, p1

    .line 439
    .line 440
    aput v1, p3, v6

    .line 441
    .line 442
    aget v1, v7, v21

    .line 443
    .line 444
    int-to-float v1, v1

    .line 445
    add-float v1, v1, p2

    .line 446
    .line 447
    aput v1, p3, v21

    .line 448
    .line 449
    aput v8, p3, v20

    .line 450
    .line 451
    aput v16, p3, v19

    .line 452
    .line 453
    return-void

    .line 454
    :cond_14
    invoke-virtual {v10, v7}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 455
    .line 456
    .line 457
    if-eqz v1, :cond_15

    .line 458
    .line 459
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 460
    .line 461
    .line 462
    move-result v1

    .line 463
    cmpg-float v1, v1, v9

    .line 464
    .line 465
    if-gtz v1, :cond_15

    .line 466
    .line 467
    aget v1, v7, v6

    .line 468
    .line 469
    sub-float v11, v11, p1

    .line 470
    .line 471
    invoke-static {v11}, Ljava/lang/Math;->round(F)I

    .line 472
    .line 473
    .line 474
    move-result v2

    .line 475
    add-int/2addr v2, v1

    .line 476
    int-to-float v1, v2

    .line 477
    add-float v1, v1, p1

    .line 478
    .line 479
    aput v1, p3, v6

    .line 480
    .line 481
    aget v1, v7, v21

    .line 482
    .line 483
    sub-float v12, v12, p2

    .line 484
    .line 485
    invoke-static {v12}, Ljava/lang/Math;->round(F)I

    .line 486
    .line 487
    .line 488
    move-result v2

    .line 489
    add-int/2addr v2, v1

    .line 490
    int-to-float v1, v2

    .line 491
    add-float v1, v1, p2

    .line 492
    .line 493
    aput v1, p3, v21

    .line 494
    .line 495
    goto :goto_a

    .line 496
    :cond_15
    aget v1, v7, v6

    .line 497
    .line 498
    int-to-float v1, v1

    .line 499
    add-float/2addr v1, v11

    .line 500
    aput v1, p3, v6

    .line 501
    .line 502
    aget v1, v7, v21

    .line 503
    .line 504
    int-to-float v1, v1

    .line 505
    add-float/2addr v1, v12

    .line 506
    aput v1, p3, v21

    .line 507
    .line 508
    :goto_a
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 509
    .line 510
    .line 511
    move-result v1

    .line 512
    cmpl-float v1, v1, v9

    .line 513
    .line 514
    if-lez v1, :cond_16

    .line 515
    .line 516
    float-to-double v1, v13

    .line 517
    mul-double v1, v1, v17

    .line 518
    .line 519
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 520
    .line 521
    .line 522
    move-result-wide v3

    .line 523
    double-to-float v3, v3

    .line 524
    aput v3, p3, v20

    .line 525
    .line 526
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    .line 527
    .line 528
    .line 529
    move-result-wide v1

    .line 530
    double-to-float v1, v1

    .line 531
    aput v1, p3, v19

    .line 532
    .line 533
    return-void

    .line 534
    :cond_16
    aput v8, p3, v20

    .line 535
    .line 536
    aput v16, p3, v19

    .line 537
    .line 538
    return-void
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
.end method

.method public final R(Landroid/graphics/Bitmap;IIZII)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v1, p1

    .line 6
    move v2, p2

    .line 7
    move v3, p3

    .line 8
    move v4, p5

    .line 9
    move v5, p6

    .line 10
    invoke-virtual/range {v0 .. v5}, Lm3/e;->f(Landroid/graphics/Bitmap;IIII)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    move-object v1, p1

    .line 15
    move v2, p2

    .line 16
    move v3, p3

    .line 17
    move v4, p5

    .line 18
    move v5, p6

    .line 19
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    if-eq p1, v1, :cond_2

    .line 22
    .line 23
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o:Z

    .line 24
    .line 25
    if-eqz p2, :cond_1

    .line 26
    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    .line 38
    .line 39
    .line 40
    :cond_1
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 41
    .line 42
    :cond_2
    iput-boolean p4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->o:Z

    .line 43
    .line 44
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r:[I

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    aput v2, p1, p2

    .line 48
    .line 49
    const/4 p3, 0x1

    .line 50
    aput v3, p1, p3

    .line 51
    .line 52
    invoke-static {p2, v4}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O:I

    .line 57
    .line 58
    invoke-static {p2, v5}, Ljava/lang/Math;->max(II)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P:I

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 68
    .line 69
    .line 70
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
.end method

.method public S(II)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 3
    .line 4
    int-to-float p1, p1

    .line 5
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 6
    .line 7
    int-to-float p1, p2

    .line 8
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 9
    .line 10
    const/high16 p1, 0x3f800000    # 1.0f

    .line 11
    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 13
    .line 14
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
.end method

.method public final T(FFFF)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t:F

    .line 7
    .line 8
    const/high16 p1, -0x40800000    # -1.0f

    .line 9
    .line 10
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 11
    .line 12
    const/high16 p1, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/lang/Math;->min(FF)F

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iput p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 23
    .line 24
    invoke-static {p1, p3}, Ljava/lang/Math;->min(FF)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 33
    .line 34
    invoke-static {v0, p4}, Ljava/lang/Math;->max(FF)F

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_0

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-void

    .line 54
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_2

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 64
    .line 65
    .line 66
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 67
    .line 68
    .line 69
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public final U(Landroid/graphics/Bitmap;III)V
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_6

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 8
    .line 9
    instance-of v1, v0, Lm3/b;

    .line 10
    .line 11
    if-eqz v1, :cond_6

    .line 12
    .line 13
    check-cast v0, Lm3/b;

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz p1, :cond_3

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_3

    .line 27
    .line 28
    if-lez p2, :cond_3

    .line 29
    .line 30
    if-gtz p3, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v3, v0, Lm3/b;->T0:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    if-ne v3, p1, :cond_1

    .line 36
    .line 37
    iget v4, v0, Lm3/b;->Y0:I

    .line 38
    .line 39
    if-ne v4, p2, :cond_1

    .line 40
    .line 41
    iget v4, v0, Lm3/b;->Z0:I

    .line 42
    .line 43
    if-ne v4, p3, :cond_1

    .line 44
    .line 45
    iget v4, v0, Lm3/b;->a1:I

    .line 46
    .line 47
    if-ne v4, p4, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    if-eq v3, p1, :cond_2

    .line 51
    .line 52
    iput-object v2, v0, Lm3/b;->V0:Landroid/graphics/BitmapShader;

    .line 53
    .line 54
    iput-object v2, v0, Lm3/b;->U0:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    :cond_2
    iput-object p1, v0, Lm3/b;->T0:Landroid/graphics/Bitmap;

    .line 57
    .line 58
    iput p2, v0, Lm3/b;->Y0:I

    .line 59
    .line 60
    iput p3, v0, Lm3/b;->Z0:I

    .line 61
    .line 62
    iput p4, v0, Lm3/b;->a1:I

    .line 63
    .line 64
    iput v1, v0, Lm3/b;->j1:I

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_3
    :goto_0
    iget-object p1, v0, Lm3/b;->T0:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    if-nez p1, :cond_4

    .line 70
    .line 71
    iget-object p1, v0, Lm3/b;->V0:Landroid/graphics/BitmapShader;

    .line 72
    .line 73
    if-nez p1, :cond_4

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_4
    iput-object v2, v0, Lm3/b;->T0:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    iput-object v2, v0, Lm3/b;->U0:Landroid/graphics/Bitmap;

    .line 79
    .line 80
    iput-object v2, v0, Lm3/b;->V0:Landroid/graphics/BitmapShader;

    .line 81
    .line 82
    iget-object p1, v0, Lm3/b;->W0:Landroid/graphics/Paint;

    .line 83
    .line 84
    invoke-virtual {p1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 85
    .line 86
    .line 87
    const/4 p1, 0x0

    .line 88
    iput p1, v0, Lm3/b;->Y0:I

    .line 89
    .line 90
    iput p1, v0, Lm3/b;->Z0:I

    .line 91
    .line 92
    const/4 p2, 0x0

    .line 93
    iput p2, v0, Lm3/b;->d1:F

    .line 94
    .line 95
    iput v1, v0, Lm3/b;->j1:I

    .line 96
    .line 97
    iget p2, v0, Lm3/b;->S0:I

    .line 98
    .line 99
    const/4 p3, 0x2

    .line 100
    if-ne p2, p3, :cond_5

    .line 101
    .line 102
    iput p1, v0, Lm3/b;->S0:I

    .line 103
    .line 104
    iget-object p1, v0, Lm3/b;->g0:Landroid/graphics/RenderNode;

    .line 105
    .line 106
    if-eqz p1, :cond_5

    .line 107
    .line 108
    invoke-static {p1}, Lcom/anagh/openliquid/internal/h0;->C(Landroid/graphics/RenderNode;)V

    .line 109
    .line 110
    .line 111
    :cond_5
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_6

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 118
    .line 119
    .line 120
    move-result p1

    .line 121
    if-nez p1, :cond_6

    .line 122
    .line 123
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 124
    .line 125
    .line 126
    :cond_6
    return-void
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public final V(Lm3/x;IIFI)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    instance-of v1, v0, Lm3/y;

    .line 4
    .line 5
    if-eqz v1, :cond_3

    .line 6
    .line 7
    check-cast v0, Lm3/y;

    .line 8
    .line 9
    iget-object v1, v0, Lm3/y;->i:Lm3/x;

    .line 10
    .line 11
    if-ne v1, p1, :cond_0

    .line 12
    .line 13
    iget v1, v0, Lm3/y;->j:I

    .line 14
    .line 15
    if-ne v1, p2, :cond_0

    .line 16
    .line 17
    iget v1, v0, Lm3/y;->k:I

    .line 18
    .line 19
    if-ne v1, p3, :cond_0

    .line 20
    .line 21
    iget v1, v0, Lm3/y;->l:F

    .line 22
    .line 23
    cmpl-float v1, v1, p4

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    iget v1, v0, Lm3/y;->p:I

    .line 28
    .line 29
    if-ne v1, p5, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iput-object p1, v0, Lm3/y;->i:Lm3/x;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    iput p2, v0, Lm3/y;->j:I

    .line 40
    .line 41
    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iput p2, v0, Lm3/y;->k:I

    .line 46
    .line 47
    const/4 p2, 0x0

    .line 48
    invoke-static {p2, p4}, Ljava/lang/Math;->max(FF)F

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    iput p3, v0, Lm3/y;->l:F

    .line 53
    .line 54
    iput p5, v0, Lm3/y;->p:I

    .line 55
    .line 56
    if-eqz p1, :cond_1

    .line 57
    .line 58
    iget-object p3, v0, Lm3/y;->u:Ljava/nio/FloatBuffer;

    .line 59
    .line 60
    if-nez p3, :cond_1

    .line 61
    .line 62
    const/16 p3, 0x20

    .line 63
    .line 64
    invoke-static {p3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    invoke-virtual {p3, p4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    iput-object p3, v0, Lm3/y;->u:Ljava/nio/FloatBuffer;

    .line 81
    .line 82
    :cond_1
    if-nez p1, :cond_2

    .line 83
    .line 84
    iput p2, v0, Lm3/y;->o:F

    .line 85
    .line 86
    invoke-virtual {v0}, Lm3/y;->r()V

    .line 87
    .line 88
    .line 89
    :cond_2
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_3

    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_3

    .line 100
    .line 101
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-void
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public final W()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 14
    .line 15
    if-gez v0, :cond_1

    .line 16
    .line 17
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 25
    return v0
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public X()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l:Landroid/graphics/Path;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-lez v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-lez v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    return v0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
    .line 31
    .line 32
    .line 33
.end method

.method public final Y(FFFF)V
    .locals 1

    .line 1
    const v0, 0x3d4ccccd    # 0.05f

    .line 2
    .line 3
    .line 4
    invoke-static {v0, p3}, Ljava/lang/Math;->max(FF)F

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    iput p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 9
    .line 10
    invoke-static {v0, p4}, Ljava/lang/Math;->max(FF)F

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    iput p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 15
    .line 16
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 17
    .line 18
    iput p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    if-eqz p2, :cond_0

    .line 28
    .line 29
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 30
    .line 31
    :cond_0
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public final Z(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 14
    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 22
    .line 23
    if-eq p1, v0, :cond_0

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 31
    .line 32
    .line 33
    :cond_2
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final a0()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_5

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 21
    .line 22
    if-eqz v0, :cond_4

    .line 23
    .line 24
    invoke-interface {v0}, Lm3/m;->e()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_4

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getRotation()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const v1, 0x3a83126f    # 0.001f

    .line 39
    .line 40
    .line 41
    cmpl-float v0, v0, v1

    .line 42
    .line 43
    if-lez v0, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r0:Landroid/view/ViewParent;

    .line 51
    .line 52
    if-eq v0, v2, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K()V

    .line 55
    .line 56
    .line 57
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 58
    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getRotation()F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    cmpl-float v0, v0, v1

    .line 70
    .line 71
    if-lez v0, :cond_4

    .line 72
    .line 73
    :goto_0
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    iget-wide v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->V:J

    .line 78
    .line 79
    sub-long v2, v0, v2

    .line 80
    .line 81
    const-wide/16 v4, 0x20

    .line 82
    .line 83
    cmp-long v6, v2, v4

    .line 84
    .line 85
    if-gez v6, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->V:J

    .line 89
    .line 90
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j()Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_5

    .line 95
    .line 96
    const/4 v0, 0x1

    .line 97
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 98
    .line 99
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 100
    .line 101
    .line 102
    :cond_5
    :goto_1
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public b0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 24
    .line 25
    .line 26
    :cond_1
    :goto_0
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final c0(FFFF)V
    .locals 1

    .line 1
    const v0, 0x3d4ccccd    # 0.05f

    .line 2
    .line 3
    .line 4
    invoke-static {v0, p3}, Ljava/lang/Math;->max(FF)F

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    iput p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 9
    .line 10
    invoke-static {v0, p4}, Ljava/lang/Math;->max(FF)F

    .line 11
    .line 12
    .line 13
    move-result p3

    .line 14
    iput p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 15
    .line 16
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 17
    .line 18
    iput p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 24
    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public d0()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    xor-int/lit8 v1, v1, 0x1

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N0:I

    .line 28
    .line 29
    invoke-virtual {p0, v0, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x(Landroid/content/Context;I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 43
    .line 44
    invoke-virtual {v0, p0}, Lm3/e;->d(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 48
    .line 49
    instance-of v3, v0, Lm3/y;

    .line 50
    .line 51
    if-eqz v3, :cond_1

    .line 52
    .line 53
    check-cast v0, Lm3/y;

    .line 54
    .line 55
    iget-object v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 56
    .line 57
    invoke-virtual {v3}, Lm3/e;->c()Lm3/x;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v0, v3}, Lm3/y;->A(Lm3/x;)V

    .line 62
    .line 63
    .line 64
    :cond_1
    const/4 v0, -0x1

    .line 65
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 66
    .line 67
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 68
    .line 69
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 70
    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-lez v0, :cond_2

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-lez v0, :cond_2

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 96
    .line 97
    iget-object v3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 98
    .line 99
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 100
    .line 101
    invoke-interface {v3, v4, v0}, Lm3/m;->h(II)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 105
    .line 106
    .line 107
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 108
    .line 109
    .line 110
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 111
    .line 112
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 113
    .line 114
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 115
    .line 116
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    .line 117
    .line 118
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 119
    .line 120
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 125
    .line 126
    if-eqz v0, :cond_4

    .line 127
    .line 128
    invoke-virtual {v0, p0}, Lm3/e;->g(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 132
    .line 133
    if-eqz v0, :cond_5

    .line 134
    .line 135
    invoke-interface {v0}, Lm3/m;->l()V

    .line 136
    .line 137
    .line 138
    :cond_5
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 139
    .line 140
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 141
    .line 142
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 143
    .line 144
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 145
    .line 146
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    .line 147
    .line 148
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 149
    .line 150
    .line 151
    return-void
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->draw(Landroid/graphics/Canvas;)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final f0()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lm3/m;->f()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 11
    .line 12
    invoke-interface {v0, v1}, Lm3/m;->g(Lm3/p;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 16
    .line 17
    iget v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 18
    .line 19
    invoke-interface {v0, v1}, Lm3/m;->k(F)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-interface {v0, v1}, Lm3/m;->o(I)V

    .line 29
    .line 30
    .line 31
    iget-object v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 32
    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    iget v4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 38
    .line 39
    iget v5, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 40
    .line 41
    iget v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y:F

    .line 42
    .line 43
    iget v7, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    .line 44
    .line 45
    iget v8, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 46
    .line 47
    invoke-interface/range {v2 .. v8}, Lm3/m;->b(FFFFFF)V

    .line 48
    .line 49
    .line 50
    :cond_0
    return-void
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

.method public final g0(FFF)V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    instance-of v1, v0, Lm3/y;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/high16 v3, 0x3f800000    # 1.0f

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast v0, Lm3/y;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v3, p3}, Ljava/lang/Math;->min(FF)F

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    invoke-static {v2, p3}, Ljava/lang/Math;->max(FF)F

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    iget v1, v0, Lm3/y;->m:F

    .line 24
    .line 25
    cmpl-float v1, v1, p1

    .line 26
    .line 27
    if-nez v1, :cond_0

    .line 28
    .line 29
    iget v1, v0, Lm3/y;->n:F

    .line 30
    .line 31
    cmpl-float v1, v1, p2

    .line 32
    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    iget v1, v0, Lm3/y;->o:F

    .line 36
    .line 37
    cmpl-float v1, v1, p3

    .line 38
    .line 39
    if-nez v1, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iput p1, v0, Lm3/y;->m:F

    .line 43
    .line 44
    iput p2, v0, Lm3/y;->n:F

    .line 45
    .line 46
    iput p3, v0, Lm3/y;->o:F

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 50
    .line 51
    const/16 v4, 0x21

    .line 52
    .line 53
    if-lt v1, v4, :cond_3

    .line 54
    .line 55
    instance-of v1, v0, Lm3/b;

    .line 56
    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    check-cast v0, Lm3/b;

    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 62
    .line 63
    .line 64
    invoke-static {v3, p3}, Ljava/lang/Math;->min(FF)F

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    invoke-static {v2, p3}, Ljava/lang/Math;->max(FF)F

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    iget v1, v0, Lm3/b;->b1:F

    .line 73
    .line 74
    cmpl-float v1, v1, p1

    .line 75
    .line 76
    if-nez v1, :cond_2

    .line 77
    .line 78
    iget v1, v0, Lm3/b;->c1:F

    .line 79
    .line 80
    cmpl-float v1, v1, p2

    .line 81
    .line 82
    if-nez v1, :cond_2

    .line 83
    .line 84
    iget v1, v0, Lm3/b;->d1:F

    .line 85
    .line 86
    cmpl-float v1, v1, p3

    .line 87
    .line 88
    if-nez v1, :cond_2

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_2
    iput p1, v0, Lm3/b;->b1:F

    .line 92
    .line 93
    iput p2, v0, Lm3/b;->c1:F

    .line 94
    .line 95
    iput p3, v0, Lm3/b;->d1:F

    .line 96
    .line 97
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_3

    .line 102
    .line 103
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    if-nez p1, :cond_3

    .line 108
    .line 109
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 110
    .line 111
    .line 112
    :cond_3
    :goto_1
    return-void
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public getBackdropBitmap()Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getBackdropManager()Lm3/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getCornerRadius()F
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v0, v0, v1

    .line 5
    .line 6
    if-ltz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-float v0, v0

    .line 21
    iget v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 22
    .line 23
    const/high16 v2, 0x3f000000    # 0.5f

    .line 24
    .line 25
    mul-float v0, v0, v2

    .line 26
    .line 27
    mul-float v0, v0, v1

    .line 28
    .line 29
    return v0

    .line 30
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t:F

    .line 31
    .line 32
    cmpl-float v1, v0, v1

    .line 33
    .line 34
    if-ltz v1, :cond_1

    .line 35
    .line 36
    return v0

    .line 37
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    return v0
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
.end method

.method public getCornerRadiusFraction()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getDefaultGlassEnabled()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public getGlassHeight()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getGlassHeightPx()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getGlassLeft()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getGlassLeftPx()F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getGlassTop()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getGlassTopPx()F
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getGlassWidth()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getGlassWidthPx()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getRefractionAmountFraction()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getRefractionHeightFraction()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getRenderer()Lm3/m;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public getSmoothPath()Landroid/graphics/Path;
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l:Landroid/graphics/Path;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    if-lez v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0:I

    .line 24
    .line 25
    iput v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0:I

    .line 26
    .line 27
    iput v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->h0:F

    .line 28
    .line 29
    int-to-float v4, v0

    .line 30
    int-to-float v5, v2

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    move v7, v6

    .line 34
    invoke-static/range {v1 .. v7}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 39
    .line 40
    :cond_0
    return-object v1
    .line 41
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
.end method

.method public getStrokeWidthPx()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 2
    .line 3
    return v0
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public final h0(IIII)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    invoke-static {v0, p4}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result p4

    .line 25
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r:[I

    .line 26
    .line 27
    aget v2, v1, v0

    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    if-ne v2, p1, :cond_1

    .line 31
    .line 32
    aget v2, v1, v3

    .line 33
    .line 34
    if-ne v2, p2, :cond_1

    .line 35
    .line 36
    iget v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O:I

    .line 37
    .line 38
    if-ne v2, p3, :cond_1

    .line 39
    .line 40
    iget v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P:I

    .line 41
    .line 42
    if-ne v2, p4, :cond_1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    aput p1, v1, v0

    .line 46
    .line 47
    aput p2, v1, v3

    .line 48
    .line 49
    iput p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O:I

    .line 50
    .line 51
    iput p4, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P:I

    .line 52
    .line 53
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 54
    .line 55
    .line 56
    :cond_2
    :goto_0
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public final j()Z
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    :cond_0
    :goto_0
    const/16 v16, 0x0

    .line 15
    .line 16
    goto/16 :goto_f

    .line 17
    .line 18
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-interface {v1}, Lm3/q;->G()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    const/4 v1, 0x0

    .line 32
    :goto_1
    invoke-direct {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getActiveBackdropBitmap()Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-direct {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getActiveContainer()Landroid/view/ViewGroup;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    if-nez v5, :cond_3

    .line 41
    .line 42
    if-nez v1, :cond_3

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    iget-boolean v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 46
    .line 47
    if-nez v6, :cond_4

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    if-eqz v6, :cond_0

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-lez v6, :cond_0

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 62
    .line 63
    .line 64
    move-result v6

    .line 65
    if-gtz v6, :cond_4

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_4
    iget-boolean v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 69
    .line 70
    const/4 v7, 0x3

    .line 71
    const/4 v8, 0x2

    .line 72
    iget-object v9, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Q:[F

    .line 73
    .line 74
    const/high16 v10, 0x3f800000    # 1.0f

    .line 75
    .line 76
    if-eqz v6, :cond_5

    .line 77
    .line 78
    iget v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 79
    .line 80
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 81
    .line 82
    .line 83
    move-result v11

    .line 84
    add-float/2addr v11, v6

    .line 85
    aput v11, v9, v2

    .line 86
    .line 87
    iget v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    add-float/2addr v11, v6

    .line 94
    aput v11, v9, v3

    .line 95
    .line 96
    aput v10, v9, v8

    .line 97
    .line 98
    const/4 v6, 0x0

    .line 99
    aput v6, v9, v7

    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 107
    .line 108
    .line 109
    move-result v11

    .line 110
    invoke-virtual {v0, v6, v11, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P(FF[F)V

    .line 111
    .line 112
    .line 113
    :goto_2
    iget-object v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 114
    .line 115
    iget-object v11, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q:[I

    .line 116
    .line 117
    if-eqz v6, :cond_6

    .line 118
    .line 119
    invoke-virtual {v6, v11}, Lm3/e;->b([I)V

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_6
    if-eqz v4, :cond_7

    .line 124
    .line 125
    invoke-virtual {v4, v11}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 126
    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_7
    iget-object v4, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r:[I

    .line 130
    .line 131
    aget v6, v4, v2

    .line 132
    .line 133
    aput v6, v11, v2

    .line 134
    .line 135
    aget v4, v4, v3

    .line 136
    .line 137
    aput v4, v11, v3

    .line 138
    .line 139
    :goto_3
    aget v13, v9, v2

    .line 140
    .line 141
    aget v14, v9, v3

    .line 142
    .line 143
    aget v4, v9, v8

    .line 144
    .line 145
    aget v6, v9, v7

    .line 146
    .line 147
    iget-object v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 148
    .line 149
    if-eqz v7, :cond_8

    .line 150
    .line 151
    iget v8, v7, Lm3/e;->h:I

    .line 152
    .line 153
    :goto_4
    move/from16 v17, v8

    .line 154
    .line 155
    goto :goto_5

    .line 156
    :cond_8
    iget v8, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O:I

    .line 157
    .line 158
    goto :goto_4

    .line 159
    :goto_5
    if-eqz v7, :cond_9

    .line 160
    .line 161
    iget v7, v7, Lm3/e;->i:I

    .line 162
    .line 163
    :goto_6
    move/from16 v18, v7

    .line 164
    .line 165
    goto :goto_7

    .line 166
    :cond_9
    iget v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P:I

    .line 167
    .line 168
    goto :goto_6

    .line 169
    :goto_7
    iget-boolean v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 170
    .line 171
    if-eqz v7, :cond_a

    .line 172
    .line 173
    iget v8, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 174
    .line 175
    move/from16 v19, v8

    .line 176
    .line 177
    goto :goto_8

    .line 178
    :cond_a
    const/high16 v19, 0x3f800000    # 1.0f

    .line 179
    .line 180
    :goto_8
    if-eqz v7, :cond_b

    .line 181
    .line 182
    iget v10, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 183
    .line 184
    move/from16 v20, v10

    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_b
    const/high16 v20, 0x3f800000    # 1.0f

    .line 188
    .line 189
    :goto_9
    iget v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D0:F

    .line 190
    .line 191
    cmpl-float v7, v13, v7

    .line 192
    .line 193
    if-nez v7, :cond_d

    .line 194
    .line 195
    iget v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E0:F

    .line 196
    .line 197
    cmpl-float v7, v14, v7

    .line 198
    .line 199
    if-nez v7, :cond_d

    .line 200
    .line 201
    iget v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 202
    .line 203
    cmpl-float v7, v19, v7

    .line 204
    .line 205
    if-nez v7, :cond_d

    .line 206
    .line 207
    iget v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 208
    .line 209
    cmpl-float v7, v20, v7

    .line 210
    .line 211
    if-eqz v7, :cond_c

    .line 212
    .line 213
    goto :goto_a

    .line 214
    :cond_c
    const/4 v7, 0x0

    .line 215
    goto :goto_b

    .line 216
    :cond_d
    :goto_a
    const/4 v7, 0x1

    .line 217
    :goto_b
    if-nez v1, :cond_f

    .line 218
    .line 219
    if-eqz v7, :cond_e

    .line 220
    .line 221
    goto :goto_c

    .line 222
    :cond_e
    move-object v9, v11

    .line 223
    move v8, v14

    .line 224
    move/from16 v11, v17

    .line 225
    .line 226
    move/from16 v12, v18

    .line 227
    .line 228
    move/from16 v10, v19

    .line 229
    .line 230
    move/from16 v14, v20

    .line 231
    .line 232
    goto :goto_d

    .line 233
    :cond_f
    :goto_c
    iget-object v12, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 234
    .line 235
    aget v15, v11, v2

    .line 236
    .line 237
    aget v16, v11, v3

    .line 238
    .line 239
    invoke-interface/range {v12 .. v20}, Lm3/m;->i(FFIIIIFF)V

    .line 240
    .line 241
    .line 242
    move-object v9, v11

    .line 243
    move v8, v14

    .line 244
    move/from16 v11, v17

    .line 245
    .line 246
    move/from16 v12, v18

    .line 247
    .line 248
    move/from16 v10, v19

    .line 249
    .line 250
    move/from16 v14, v20

    .line 251
    .line 252
    iput v13, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D0:F

    .line 253
    .line 254
    iput v8, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E0:F

    .line 255
    .line 256
    :goto_d
    if-nez v5, :cond_10

    .line 257
    .line 258
    iput v10, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 259
    .line 260
    iput v14, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 261
    .line 262
    return v7

    .line 263
    :cond_10
    iget-boolean v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 264
    .line 265
    if-nez v7, :cond_12

    .line 266
    .line 267
    iget-object v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 268
    .line 269
    if-eqz v7, :cond_12

    .line 270
    .line 271
    if-lez v11, :cond_12

    .line 272
    .line 273
    if-lez v12, :cond_12

    .line 274
    .line 275
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 280
    .line 281
    .line 282
    move-result v15

    .line 283
    if-lez v7, :cond_12

    .line 284
    .line 285
    if-lez v15, :cond_12

    .line 286
    .line 287
    int-to-float v7, v7

    .line 288
    add-float/2addr v7, v13

    .line 289
    const/16 v16, 0x0

    .line 290
    .line 291
    aget v2, v9, v16

    .line 292
    .line 293
    const/16 v17, 0x1

    .line 294
    .line 295
    int-to-float v3, v2

    .line 296
    cmpg-float v3, v7, v3

    .line 297
    .line 298
    if-lez v3, :cond_11

    .line 299
    .line 300
    add-int/2addr v2, v11

    .line 301
    int-to-float v2, v2

    .line 302
    cmpl-float v2, v13, v2

    .line 303
    .line 304
    if-gez v2, :cond_11

    .line 305
    .line 306
    int-to-float v2, v15

    .line 307
    add-float/2addr v2, v8

    .line 308
    aget v3, v9, v17

    .line 309
    .line 310
    int-to-float v7, v3

    .line 311
    cmpg-float v2, v2, v7

    .line 312
    .line 313
    if-lez v2, :cond_11

    .line 314
    .line 315
    add-int/2addr v3, v12

    .line 316
    int-to-float v2, v3

    .line 317
    cmpl-float v2, v8, v2

    .line 318
    .line 319
    if-ltz v2, :cond_13

    .line 320
    .line 321
    :cond_11
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 322
    .line 323
    iput v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 324
    .line 325
    return v16

    .line 326
    :cond_12
    const/16 v16, 0x0

    .line 327
    .line 328
    const/16 v17, 0x1

    .line 329
    .line 330
    :cond_13
    aget v2, v9, v16

    .line 331
    .line 332
    int-to-float v2, v2

    .line 333
    sub-float v2, v13, v2

    .line 334
    .line 335
    aget v3, v9, v17

    .line 336
    .line 337
    int-to-float v3, v3

    .line 338
    sub-float v3, v8, v3

    .line 339
    .line 340
    iget-object v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 341
    .line 342
    if-eqz v7, :cond_14

    .line 343
    .line 344
    iget v7, v7, Lm3/e;->j:I

    .line 345
    .line 346
    goto :goto_e

    .line 347
    :cond_14
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->getGenerationId()I

    .line 348
    .line 349
    .line 350
    move-result v7

    .line 351
    :goto_e
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 352
    .line 353
    cmpl-float v15, v2, v15

    .line 354
    .line 355
    if-nez v15, :cond_15

    .line 356
    .line 357
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 358
    .line 359
    cmpl-float v15, v3, v15

    .line 360
    .line 361
    if-nez v15, :cond_15

    .line 362
    .line 363
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 364
    .line 365
    cmpl-float v15, v4, v15

    .line 366
    .line 367
    if-nez v15, :cond_15

    .line 368
    .line 369
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    .line 370
    .line 371
    cmpl-float v15, v6, v15

    .line 372
    .line 373
    if-nez v15, :cond_15

    .line 374
    .line 375
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 376
    .line 377
    cmpl-float v15, v10, v15

    .line 378
    .line 379
    if-nez v15, :cond_15

    .line 380
    .line 381
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 382
    .line 383
    cmpl-float v15, v14, v15

    .line 384
    .line 385
    if-nez v15, :cond_15

    .line 386
    .line 387
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W:I

    .line 388
    .line 389
    if-ne v11, v15, :cond_15

    .line 390
    .line 391
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->a0:I

    .line 392
    .line 393
    if-ne v12, v15, :cond_15

    .line 394
    .line 395
    iget-object v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 396
    .line 397
    if-ne v5, v15, :cond_15

    .line 398
    .line 399
    iget v15, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0:I

    .line 400
    .line 401
    if-ne v7, v15, :cond_15

    .line 402
    .line 403
    if-nez v1, :cond_15

    .line 404
    .line 405
    goto :goto_f

    .line 406
    :cond_15
    iput v2, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 407
    .line 408
    iput v3, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 409
    .line 410
    iput v4, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 411
    .line 412
    iput v6, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    .line 413
    .line 414
    iput v10, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 415
    .line 416
    iput v14, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 417
    .line 418
    iput v11, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W:I

    .line 419
    .line 420
    iput v12, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->a0:I

    .line 421
    .line 422
    iput-object v5, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 423
    .line 424
    iput v7, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0:I

    .line 425
    .line 426
    move v14, v6

    .line 427
    move v6, v7

    .line 428
    move v7, v13

    .line 429
    move v13, v4

    .line 430
    iget-object v4, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 431
    .line 432
    move-object v1, v9

    .line 433
    aget v9, v1, v16

    .line 434
    .line 435
    aget v10, v1, v17

    .line 436
    .line 437
    invoke-interface/range {v4 .. v14}, Lm3/m;->j(Landroid/graphics/Bitmap;IFFIIIIFF)V

    .line 438
    .line 439
    .line 440
    return v17

    .line 441
    :goto_f
    return v16
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
.end method

.method public onAttachedToWindow()V
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    goto :goto_0

    .line 5
    :catchall_0
    nop

    .line 6
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K()V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_6

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 16
    .line 17
    if-nez v0, :cond_3

    .line 18
    .line 19
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    :cond_0
    sget v0, Lw3/P;->c:F

    .line 28
    .line 29
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 30
    .line 31
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 32
    .line 33
    invoke-static {v0}, Lw3/P;->a(F)F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 38
    .line 39
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    .line 40
    .line 41
    invoke-static {v0}, Lw3/P;->b(F)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 46
    .line 47
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W()Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    xor-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N0:I

    .line 61
    .line 62
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x(Landroid/content/Context;I)V

    .line 63
    .line 64
    .line 65
    const/4 v0, -0x1

    .line 66
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 67
    .line 68
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 69
    .line 70
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 71
    .line 72
    if-eqz v0, :cond_2

    .line 73
    .line 74
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-lez v0, :cond_2

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-lez v0, :cond_2

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->e0:I

    .line 97
    .line 98
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 99
    .line 100
    iget v2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0:I

    .line 101
    .line 102
    invoke-interface {v1, v2, v0}, Lm3/m;->h(II)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 106
    .line 107
    .line 108
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 109
    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->willNotDraw()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->W()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_4

    .line 123
    .line 124
    const/4 v0, 0x0

    .line 125
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 126
    .line 127
    .line 128
    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 129
    .line 130
    if-eqz v0, :cond_5

    .line 131
    .line 132
    invoke-virtual {v0, p0}, Lm3/e;->d(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 136
    .line 137
    instance-of v1, v0, Lm3/y;

    .line 138
    .line 139
    if-eqz v1, :cond_5

    .line 140
    .line 141
    check-cast v0, Lm3/y;

    .line 142
    .line 143
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 144
    .line 145
    invoke-virtual {v1}, Lm3/e;->c()Lm3/x;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v0, v1}, Lm3/y;->A(Lm3/x;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 153
    .line 154
    .line 155
    :cond_6
    return-void
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F0:LB3/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r0:Landroid/view/ViewParent;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s0:Lcom/anagh/openliquid/internal/V2;

    .line 13
    .line 14
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t0:Lcom/anagh/openliquid/internal/Hotseat;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u0:Landroid/view/View;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v0:Lcom/anagh/openliquid/internal/DragLayer;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w0:Landroid/view/View;

    .line 21
    .line 22
    :try_start_0
    invoke-super {p0}, Landroid/widget/FrameLayout;->onDetachedFromWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    nop

    .line 27
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 28
    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    invoke-virtual {v1, p0}, Lm3/e;->g(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 35
    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    invoke-interface {v1}, Lm3/m;->l()V

    .line 39
    .line 40
    .line 41
    :cond_1
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 42
    .line 43
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 44
    .line 45
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 46
    .line 47
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 48
    .line 49
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 50
    .line 51
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    .line 52
    .line 53
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D0:F

    .line 54
    .line 55
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E0:F

    .line 56
    .line 57
    const/high16 v0, 0x3f800000    # 1.0f

    .line 58
    .line 59
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 60
    .line 61
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 62
    .line 63
    return-void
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

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->X()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l:Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {p0, p1, v0, v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s(Landroid/graphics/Canvas;Landroid/graphics/Path;FF)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 28
    .line 29
    if-gez v0, :cond_1

    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {p0, p1, v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u(Landroid/graphics/Canvas;FF)V

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onDraw(Landroid/graphics/Canvas;)V

    .line 47
    .line 48
    .line 49
    return-void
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

.method public onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Landroid/widget/FrameLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Z(Z)V

    .line 5
    .line 6
    .line 7
    return-void
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
.end method

.method public onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/widget/FrameLayout;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F0:LB3/l;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
.end method

.method public final q()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 8
    .line 9
    cmpl-float v0, v0, v1

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 14
    .line 15
    cmpl-float v0, v0, v1

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 22
    .line 23
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L0:F

    .line 24
    .line 25
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M0:F

    .line 26
    .line 27
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B0:F

    .line 28
    .line 29
    iput v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C0:F

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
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
.end method

.method public final r()V
    .locals 6

    .line 1
    const/4 v2, 0x0

    .line 2
    const/4 v3, 0x0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->V(Lm3/x;IIFI)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1, v2, v2, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U(Landroid/graphics/Bitmap;III)V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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

.method public final requestRectangleOnScreen(Landroid/graphics/Rect;Z)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final s(Landroid/graphics/Canvas;Landroid/graphics/Path;FF)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_9

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x0:Z

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j()Z

    .line 22
    .line 23
    .line 24
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l:Landroid/graphics/Path;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    if-ne p2, v0, :cond_4

    .line 28
    .line 29
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 30
    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 40
    .line 41
    instance-of v0, v0, Lm3/b;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    invoke-interface {v0}, Lm3/q;->G()Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    if-eqz v0, :cond_2

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    const/4 v0, 0x0

    .line 58
    :goto_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->isHardwareAccelerated()Z

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_3

    .line 63
    .line 64
    if-nez v0, :cond_4

    .line 65
    .line 66
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 67
    .line 68
    if-nez v0, :cond_4

    .line 69
    .line 70
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    invoke-interface {v0}, Lm3/q;->G()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const/high16 v3, 0x3f000000    # 0.5f

    .line 85
    .line 86
    cmpl-float v0, v0, v3

    .line 87
    .line 88
    if-lez v0, :cond_4

    .line 89
    .line 90
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    int-to-float v3, v3

    .line 107
    const v4, 0x3efd70a4    # 0.495f

    .line 108
    .line 109
    .line 110
    mul-float v3, v3, v4

    .line 111
    .line 112
    cmpg-float v0, v0, v3

    .line 113
    .line 114
    if-gez v0, :cond_4

    .line 115
    .line 116
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getSmoothPath()Landroid/graphics/Path;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    :cond_4
    if-nez p2, :cond_5

    .line 121
    .line 122
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 123
    .line 124
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 125
    .line 126
    .line 127
    :cond_5
    const/4 v0, 0x0

    .line 128
    cmpl-float v3, p3, v0

    .line 129
    .line 130
    if-nez v3, :cond_6

    .line 131
    .line 132
    cmpl-float v0, p4, v0

    .line 133
    .line 134
    if-eqz v0, :cond_7

    .line 135
    .line 136
    :cond_6
    const/4 v1, 0x1

    .line 137
    :cond_7
    if-eqz v1, :cond_8

    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, p3, p4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 143
    .line 144
    .line 145
    :cond_8
    iget-object p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 146
    .line 147
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O()I

    .line 148
    .line 149
    .line 150
    move-result p4

    .line 151
    invoke-interface {p3, p4}, Lm3/m;->o(I)V

    .line 152
    .line 153
    .line 154
    iget-object p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 155
    .line 156
    invoke-interface {p3, p1, p2}, Lm3/m;->n(Landroid/graphics/Canvas;Landroid/graphics/Path;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w(Landroid/graphics/Canvas;Landroid/graphics/Path;)V

    .line 160
    .line 161
    .line 162
    if-eqz v1, :cond_9

    .line 163
    .line 164
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 165
    .line 166
    .line 167
    :cond_9
    :goto_2
    return-void
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public setApplyThemeOverlay(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J:Z

    .line 7
    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-interface {p1, v0}, Lm3/m;->o(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setBackdropBitmap(Landroid/graphics/Bitmap;)V
    .locals 7

    .line 1
    const/4 v6, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v5, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setBackdropManager(Lm3/e;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lm3/e;->g(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 9
    .line 10
    .line 11
    :cond_1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 12
    .line 13
    if-eqz p1, :cond_2

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_2

    .line 20
    .line 21
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 22
    .line 23
    invoke-virtual {p1, p0}, Lm3/e;->d(Lcom/anagh/openliquid/internal/core/LiquidGlassView;)V

    .line 24
    .line 25
    .line 26
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 27
    .line 28
    instance-of v0, p1, Lm3/y;

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    if-eqz v0, :cond_4

    .line 32
    .line 33
    check-cast p1, Lm3/y;

    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    invoke-virtual {v0}, Lm3/e;->c()Lm3/x;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    goto :goto_0

    .line 44
    :cond_3
    move-object v0, v1

    .line 45
    :goto_0
    invoke-virtual {p1, v0}, Lm3/y;->A(Lm3/x;)V

    .line 46
    .line 47
    .line 48
    :cond_4
    iput-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 57
    .line 58
    .line 59
    :cond_5
    :goto_1
    return-void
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

.method public setChromaticAberration(F)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setCornerRadius(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t:F

    .line 7
    .line 8
    const/high16 p1, -0x40800000    # -1.0f

    .line 9
    .line 10
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void

    .line 26
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 36
    .line 37
    .line 38
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
    .line 40
    .line 41
    return-void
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

.method public setCornerRadiusFraction(F)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s:F

    .line 13
    .line 14
    const/high16 p1, -0x40800000    # -1.0f

    .line 15
    .line 16
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->t:F

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z()Z

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void

    .line 32
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 42
    .line 43
    .line 44
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 45
    .line 46
    .line 47
    return-void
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

.method public setDepthEffect(F)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y:F

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 18
    .line 19
    .line 20
    return-void
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setExplicitGlassStyle(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setExplicitOverlayColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I:I

    .line 7
    .line 8
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-interface {p1, v0}, Lm3/m;->o(I)V

    .line 17
    .line 18
    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setExplicitSeasonalOverlay(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L:I

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setFollowGlobalGlassStyleWhenIgnored(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 16
    .line 17
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 18
    .line 19
    iget p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    .line 20
    .line 21
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    :goto_0
    sget p1, Lw3/P;->c:F

    .line 25
    .line 26
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 27
    .line 28
    iget p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 29
    .line 30
    invoke-static {p1}, Lw3/P;->a(F)F

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 35
    .line 36
    iget p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    .line 37
    .line 38
    invoke-static {p1}, Lw3/P;->b(F)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 43
    .line 44
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 45
    .line 46
    .line 47
    return-void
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

.method public setGlassEnabled(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setHighlightAngle(F)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A:F

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 4
    .line 5
    sget-object v0, Lm3/p;->l:Lm3/p;

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    sget-object p1, Lm3/p;->k:Lm3/p;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setHighlightBlendMode(Lm3/o;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1}, Lm3/m;->f()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setHighlightStyle(Lm3/p;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lm3/m;->g(Lm3/p;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 11
    .line 12
    .line 13
    return-void
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setIgnoreGlobalToggle(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 9
    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setLiveBackdropSource(Lm3/q;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 7
    .line 8
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 9
    .line 10
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D0:F

    .line 11
    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E0:F

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lm3/m;->m(Lm3/q;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->i0:Z

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 28
    .line 29
    .line 30
    return-void
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setMotionLodEnabled(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lm3/m;->d(Z)V

    .line 13
    .line 14
    .line 15
    if-nez p1, :cond_4

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_4

    .line 22
    .line 23
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_4

    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 30
    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-interface {p1}, Lm3/q;->G()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    :goto_0
    const/4 v0, 0x0

    .line 43
    if-eqz p1, :cond_2

    .line 44
    .line 45
    iget-object v1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 46
    .line 47
    instance-of v1, v1, Lm3/b;

    .line 48
    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    iget p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    .line 52
    .line 53
    cmpl-float p1, p1, v0

    .line 54
    .line 55
    if-lez p1, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_2
    if-eqz p1, :cond_3

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I()V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_3
    iget p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z:F

    .line 71
    .line 72
    cmpl-float p1, p1, v0

    .line 73
    .line 74
    if-lez p1, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    const/16 v0, 0x118

    .line 89
    .line 90
    if-gt p1, v0, :cond_4

    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 93
    .line 94
    .line 95
    :cond_4
    :goto_1
    return-void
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

.method public setRefractionAmountFraction(F)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->x:F

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :cond_0
    invoke-static {p1}, Lw3/P;->b(F)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    :cond_1
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->v:F

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setRefractionHeightFraction(F)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w:F

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    :cond_0
    invoke-static {p1}, Lw3/P;->a(F)F

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    :cond_1
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u:F

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setRenderer(Lm3/m;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lm3/m;->c()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 11
    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R:F

    .line 13
    .line 14
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S:F

    .line 15
    .line 16
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T:F

    .line 17
    .line 18
    iput v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U:F

    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0:Landroid/graphics/Bitmap;

    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    instance-of v0, p1, Lm3/y;

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    check-cast p1, Lm3/y;

    .line 34
    .line 35
    invoke-virtual {v0}, Lm3/e;->c()Lm3/x;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Lm3/y;->A(Lm3/x;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 43
    .line 44
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 45
    .line 46
    .line 47
    invoke-interface {p1}, Lm3/m;->a()V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    invoke-interface {p1, v0, v1}, Lm3/m;->h(II)V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 64
    .line 65
    invoke-interface {p1}, Lm3/m;->f()V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 69
    .line 70
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 71
    .line 72
    invoke-interface {p1, v0}, Lm3/m;->g(Lm3/p;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 76
    .line 77
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 78
    .line 79
    invoke-interface {p1, v0}, Lm3/m;->k(F)V

    .line 80
    .line 81
    .line 82
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 83
    .line 84
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 85
    .line 86
    invoke-interface {p1, v0}, Lm3/m;->d(Z)V

    .line 87
    .line 88
    .line 89
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 90
    .line 91
    if-eqz p1, :cond_2

    .line 92
    .line 93
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 94
    .line 95
    invoke-interface {v0, p1}, Lm3/m;->m(Lm3/q;)V

    .line 96
    .line 97
    .line 98
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j()Z

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 105
    .line 106
    .line 107
    return-void
    .line 108
.end method

.method public setScaleX(F)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setScaleX(F)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setScaleY(F)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/Float;->isInfinite(F)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setScaleY(F)V

    .line 15
    .line 16
    .line 17
    :cond_1
    :goto_0
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setSnowflakesEnabled(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z0:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->z0:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setStrokeWidthPx(F)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-interface {v0, p1}, Lm3/m;->k(F)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final t(Landroid/graphics/Canvas;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getSmoothPath()Landroid/graphics/Path;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, p1, v0, v1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->s(Landroid/graphics/Canvas;Landroid/graphics/Path;FF)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->C()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K:I

    .line 27
    .line 28
    if-gez v0, :cond_1

    .line 29
    .line 30
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    :cond_1
    invoke-virtual {p0, p1, v1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->u(Landroid/graphics/Canvas;FF)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
    .line 38
    .line 39
.end method

.method public final u(Landroid/graphics/Canvas;FF)V
    .locals 10

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-lez v0, :cond_19

    .line 10
    .line 11
    if-gtz v1, :cond_0

    .line 12
    .line 13
    goto/16 :goto_b

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getSmoothPath()Landroid/graphics/Path;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    cmpl-float v5, p2, v2

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    cmpl-float v2, p3, v2

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x0

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    :goto_0
    const/4 v2, 0x1

    .line 38
    :goto_1
    if-eqz v2, :cond_3

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2, p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 44
    .line 45
    .line 46
    :cond_3
    if-ne v0, v4, :cond_17

    .line 47
    .line 48
    invoke-static {}, Ll3/f;->k()Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v5, 0x0

    .line 53
    if-eqz v0, :cond_4

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    move-object v0, v5

    .line 61
    :goto_2
    if-eqz v0, :cond_6

    .line 62
    .line 63
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H0:Z

    .line 64
    .line 65
    if-eqz v6, :cond_5

    .line 66
    .line 67
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M:Z

    .line 68
    .line 69
    if-eqz v6, :cond_6

    .line 70
    .line 71
    :cond_5
    iget-object v6, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 72
    .line 73
    if-eqz v6, :cond_6

    .line 74
    .line 75
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_6

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 83
    .line 84
    if-eqz v6, :cond_7

    .line 85
    .line 86
    iget-object v6, v6, Lm3/e;->a:Landroid/graphics/Bitmap;

    .line 87
    .line 88
    if-eqz v6, :cond_7

    .line 89
    .line 90
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-nez v7, :cond_7

    .line 95
    .line 96
    goto :goto_3

    .line 97
    :cond_7
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 98
    .line 99
    if-eqz v6, :cond_8

    .line 100
    .line 101
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-nez v6, :cond_8

    .line 106
    .line 107
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n:Landroid/graphics/Bitmap;

    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_8
    if-eqz v0, :cond_9

    .line 111
    .line 112
    iget-object v6, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :cond_9
    move-object v6, v5

    .line 116
    :goto_3
    if-eqz v6, :cond_16

    .line 117
    .line 118
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-nez v0, :cond_16

    .line 123
    .line 124
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G:Landroid/graphics/Bitmap;

    .line 125
    .line 126
    if-ne v0, v6, :cond_a

    .line 127
    .line 128
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H:Landroid/graphics/BitmapShader;

    .line 129
    .line 130
    if-nez v0, :cond_b

    .line 131
    .line 132
    :cond_a
    iput-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G:Landroid/graphics/Bitmap;

    .line 133
    .line 134
    new-instance v0, Landroid/graphics/BitmapShader;

    .line 135
    .line 136
    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 137
    .line 138
    invoke-direct {v0, v6, v7, v7}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 139
    .line 140
    .line 141
    iput-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H:Landroid/graphics/BitmapShader;

    .line 142
    .line 143
    :cond_b
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 144
    .line 145
    if-eqz v0, :cond_c

    .line 146
    .line 147
    iget v0, v0, Lm3/e;->h:I

    .line 148
    .line 149
    if-lez v0, :cond_c

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_c
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O:I

    .line 153
    .line 154
    if-lez v0, :cond_d

    .line 155
    .line 156
    goto :goto_5

    .line 157
    :cond_d
    invoke-static {}, Ll3/f;->k()Lcom/anagh/openliquid/internal/Launcher;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    if-eqz v0, :cond_e

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    goto :goto_4

    .line 168
    :cond_e
    move-object v0, v5

    .line 169
    :goto_4
    if-eqz v0, :cond_f

    .line 170
    .line 171
    invoke-virtual {v0}, Ll3/f;->m()I

    .line 172
    .line 173
    .line 174
    move-result v7

    .line 175
    if-lez v7, :cond_f

    .line 176
    .line 177
    invoke-virtual {v0}, Ll3/f;->m()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    goto :goto_5

    .line 182
    :cond_f
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    :goto_5
    iget-object v7, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 187
    .line 188
    if-eqz v7, :cond_10

    .line 189
    .line 190
    iget v7, v7, Lm3/e;->i:I

    .line 191
    .line 192
    if-lez v7, :cond_10

    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_10
    iget v7, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->P:I

    .line 196
    .line 197
    if-lez v7, :cond_11

    .line 198
    .line 199
    goto :goto_7

    .line 200
    :cond_11
    invoke-static {}, Ll3/f;->k()Lcom/anagh/openliquid/internal/Launcher;

    .line 201
    .line 202
    .line 203
    move-result-object v7

    .line 204
    if-eqz v7, :cond_12

    .line 205
    .line 206
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 207
    .line 208
    .line 209
    move-result-object v7

    .line 210
    goto :goto_6

    .line 211
    :cond_12
    move-object v7, v5

    .line 212
    :goto_6
    if-eqz v7, :cond_13

    .line 213
    .line 214
    invoke-virtual {v7}, Ll3/f;->l()I

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    if-lez v8, :cond_13

    .line 219
    .line 220
    invoke-virtual {v7}, Ll3/f;->l()I

    .line 221
    .line 222
    .line 223
    move-result v7

    .line 224
    goto :goto_7

    .line 225
    :cond_13
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    :goto_7
    int-to-float v0, v0

    .line 230
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 231
    .line 232
    .line 233
    move-result v8

    .line 234
    int-to-float v8, v8

    .line 235
    const/high16 v9, 0x3f800000    # 1.0f

    .line 236
    .line 237
    invoke-static {v9, v8}, Ljava/lang/Math;->max(FF)F

    .line 238
    .line 239
    .line 240
    move-result v8

    .line 241
    div-float/2addr v0, v8

    .line 242
    int-to-float v7, v7

    .line 243
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 244
    .line 245
    .line 246
    move-result v6

    .line 247
    int-to-float v6, v6

    .line 248
    invoke-static {v9, v6}, Ljava/lang/Math;->max(FF)F

    .line 249
    .line 250
    .line 251
    move-result v6

    .line 252
    div-float/2addr v7, v6

    .line 253
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->I0:Z

    .line 254
    .line 255
    if-eqz v6, :cond_14

    .line 256
    .line 257
    iget p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->J0:F

    .line 258
    .line 259
    iget p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->K0:F

    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_14
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->p:[I

    .line 263
    .line 264
    invoke-virtual {p0, v6}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 265
    .line 266
    .line 267
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->p:[I

    .line 268
    .line 269
    aget v8, v6, v3

    .line 270
    .line 271
    int-to-float v8, v8

    .line 272
    add-float/2addr p2, v8

    .line 273
    aget v6, v6, v4

    .line 274
    .line 275
    int-to-float v6, v6

    .line 276
    add-float/2addr p3, v6

    .line 277
    :goto_8
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 278
    .line 279
    if-eqz v6, :cond_15

    .line 280
    .line 281
    iget-object v8, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q:[I

    .line 282
    .line 283
    invoke-virtual {v6, v8}, Lm3/e;->b([I)V

    .line 284
    .line 285
    .line 286
    goto :goto_9

    .line 287
    :cond_15
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q:[I

    .line 288
    .line 289
    iget-object v8, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r:[I

    .line 290
    .line 291
    aget v9, v8, v3

    .line 292
    .line 293
    aput v9, v6, v3

    .line 294
    .line 295
    aget v8, v8, v4

    .line 296
    .line 297
    aput v8, v6, v4

    .line 298
    .line 299
    :goto_9
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F:Landroid/graphics/Matrix;

    .line 300
    .line 301
    invoke-virtual {v6, v0, v7}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 302
    .line 303
    .line 304
    iget-object v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F:Landroid/graphics/Matrix;

    .line 305
    .line 306
    iget-object v6, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q:[I

    .line 307
    .line 308
    aget v3, v6, v3

    .line 309
    .line 310
    int-to-float v3, v3

    .line 311
    sub-float/2addr v3, p2

    .line 312
    aget p2, v6, v4

    .line 313
    .line 314
    int-to-float p2, p2

    .line 315
    sub-float/2addr p2, p3

    .line 316
    invoke-virtual {v0, v3, p2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 317
    .line 318
    .line 319
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H:Landroid/graphics/BitmapShader;

    .line 320
    .line 321
    iget-object p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->F:Landroid/graphics/Matrix;

    .line 322
    .line 323
    invoke-virtual {p2, p3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 324
    .line 325
    .line 326
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E:Landroid/graphics/Paint;

    .line 327
    .line 328
    iget-object p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->H:Landroid/graphics/BitmapShader;

    .line 329
    .line 330
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 331
    .line 332
    .line 333
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E:Landroid/graphics/Paint;

    .line 334
    .line 335
    const/4 p3, -0x1

    .line 336
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 337
    .line 338
    .line 339
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E:Landroid/graphics/Paint;

    .line 340
    .line 341
    invoke-virtual {p1, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 342
    .line 343
    .line 344
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E:Landroid/graphics/Paint;

    .line 345
    .line 346
    invoke-virtual {p2, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 347
    .line 348
    .line 349
    :cond_16
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 350
    .line 351
    const p3, 0x28ffffff

    .line 352
    .line 353
    .line 354
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 355
    .line 356
    .line 357
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 358
    .line 359
    invoke-virtual {p1, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 360
    .line 361
    .line 362
    goto :goto_a

    .line 363
    :cond_17
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 364
    .line 365
    const p3, 0x36ffffff

    .line 366
    .line 367
    .line 368
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 369
    .line 370
    .line 371
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 372
    .line 373
    invoke-virtual {p1, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 374
    .line 375
    .line 376
    :goto_a
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->O()I

    .line 377
    .line 378
    .line 379
    move-result p2

    .line 380
    if-eqz p2, :cond_18

    .line 381
    .line 382
    iget-object p3, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 383
    .line 384
    invoke-virtual {p3, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 385
    .line 386
    .line 387
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->D:Landroid/graphics/Paint;

    .line 388
    .line 389
    invoke-virtual {p1, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 390
    .line 391
    .line 392
    :cond_18
    invoke-virtual {p0, p1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->w(Landroid/graphics/Canvas;Landroid/graphics/Path;)V

    .line 393
    .line 394
    .line 395
    if-eqz v2, :cond_19

    .line 396
    .line 397
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 398
    .line 399
    .line 400
    :cond_19
    :goto_b
    return-void
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
    .line 943
    .line 944
    .line 945
.end method

.method public final w(Landroid/graphics/Canvas;Landroid/graphics/Path;)V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->E()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_5

    .line 8
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L:I

    .line 9
    .line 10
    if-ltz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    move v7, v0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 15
    .line 16
    iget v0, v0, Lw3/O;->q:I

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    sget v0, Lw3/G;->a:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-eq v7, v0, :cond_3

    .line 23
    .line 24
    const/4 v0, 0x3

    .line 25
    if-ne v7, v0, :cond_2

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_2
    return-void

    .line 29
    :cond_3
    :goto_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidth()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeight()I

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-lez v3, :cond_6

    .line 38
    .line 39
    if-gtz v4, :cond_4

    .line 40
    .line 41
    goto :goto_5

    .line 42
    :cond_4
    if-eqz p2, :cond_5

    .line 43
    .line 44
    invoke-virtual {p2}, Landroid/graphics/Path;->isEmpty()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    :goto_3
    move-object v2, p2

    .line 51
    goto :goto_4

    .line 52
    :cond_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getSmoothPath()Landroid/graphics/Path;

    .line 53
    .line 54
    .line 55
    move-result-object p2

    .line 56
    goto :goto_3

    .line 57
    :goto_4
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 62
    .line 63
    .line 64
    move-result-object p2

    .line 65
    iget v5, p2, Landroid/util/DisplayMetrics;->density:F

    .line 66
    .line 67
    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 68
    .line 69
    .line 70
    move-result v6

    .line 71
    const/high16 v8, 0x3f800000    # 1.0f

    .line 72
    .line 73
    move-object v1, p1

    .line 74
    invoke-static/range {v1 .. v8}, Lw3/G;->f(Landroid/graphics/Canvas;Landroid/graphics/Path;IIFIIF)V

    .line 75
    .line 76
    .line 77
    :cond_6
    :goto_5
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method public final x(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    goto :goto_2

    .line 8
    :cond_0
    if-eqz p2, :cond_1

    .line 9
    .line 10
    invoke-static {p2}, Lm3/n;->e(I)Lm3/m;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 p2, 0x21

    .line 20
    .line 21
    if-lt p1, p2, :cond_2

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    const/4 p1, 0x2

    .line 26
    :goto_0
    invoke-static {p1}, Lm3/n;->e(I)Lm3/m;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    iput-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 31
    .line 32
    :goto_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 33
    .line 34
    if-eqz p1, :cond_5

    .line 35
    .line 36
    instance-of p2, p1, Lm3/y;

    .line 37
    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m:Lm3/e;

    .line 41
    .line 42
    if-eqz p2, :cond_3

    .line 43
    .line 44
    check-cast p1, Lm3/y;

    .line 45
    .line 46
    invoke-virtual {p2}, Lm3/e;->c()Lm3/x;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p1, p2}, Lm3/y;->A(Lm3/x;)V

    .line 51
    .line 52
    .line 53
    :cond_3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 54
    .line 55
    invoke-interface {p1}, Lm3/m;->a()V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 59
    .line 60
    invoke-interface {p1}, Lm3/m;->f()V

    .line 61
    .line 62
    .line 63
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 64
    .line 65
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->N:Lm3/p;

    .line 66
    .line 67
    invoke-interface {p1, p2}, Lm3/m;->g(Lm3/p;)V

    .line 68
    .line 69
    .line 70
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 71
    .line 72
    iget p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B:F

    .line 73
    .line 74
    invoke-interface {p1, p2}, Lm3/m;->k(F)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 78
    .line 79
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->y0:Z

    .line 80
    .line 81
    invoke-interface {p1, p2}, Lm3/m;->d(Z)V

    .line 82
    .line 83
    .line 84
    iget-object p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->A0:Lm3/q;

    .line 85
    .line 86
    if-eqz p1, :cond_4

    .line 87
    .line 88
    iget-object p2, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k:Lm3/m;

    .line 89
    .line 90
    invoke-interface {p2, p1}, Lm3/m;->m(Lm3/q;)V

    .line 91
    .line 92
    .line 93
    :cond_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->f0()V

    .line 94
    .line 95
    .line 96
    :cond_5
    :goto_2
    return-void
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method public z()Z
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;

    return v0
.end method
