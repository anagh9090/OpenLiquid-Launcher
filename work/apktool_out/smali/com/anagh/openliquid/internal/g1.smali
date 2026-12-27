.class public final Lcom/anagh/openliquid/internal/g1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final A:I

.field public final B:I

.field public final C:Z

.field public final D:Lw3/k0;

.field public final a:F

.field public final b:Z

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:F

.field public final h:I

.field public final i:I

.field public final j:F

.field public final k:I

.field public final l:I

.field public final m:Ljava/lang/String;

.field public final n:I

.field public final o:F

.field public final p:I

.field public final q:Lcom/anagh/openliquid/internal/b0;

.field public final r:Lcom/anagh/openliquid/internal/b0;

.field public final s:F

.field public final t:F

.field public final u:Landroid/view/WindowManager;

.field public final v:Landroid/content/Context;

.field public final w:Z

.field public x:Z

.field public final y:I

.field public final z:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x3f19999a    # 0.6f

    .line 2
    iput v0, p0, Lcom/anagh/openliquid/internal/g1;->a:F

    .line 3
    sget-boolean v0, Lcom/anagh/openliquid/internal/A2;->b:Z

    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/g1;->b:Z

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/g1;->w:Z

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/g1;->x:Z

    .line 6
    iput v0, p0, Lcom/anagh/openliquid/internal/g1;->y:I

    .line 7
    iput v0, p0, Lcom/anagh/openliquid/internal/g1;->z:I

    .line 8
    iput v0, p0, Lcom/anagh/openliquid/internal/g1;->A:I

    .line 9
    iput v0, p0, Lcom/anagh/openliquid/internal/g1;->B:I

    .line 10
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/g1;->C:Z

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 53

    move-object/from16 v2, p0

    move-object/from16 v1, p1

    const/4 v3, -0x1

    .line 36
    const-string v4, "android"

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    const v5, 0x3f19999a    # 0.6f

    .line 37
    iput v5, v2, Lcom/anagh/openliquid/internal/g1;->a:F

    .line 38
    sget-boolean v5, Lcom/anagh/openliquid/internal/A2;->b:Z

    iput-boolean v5, v2, Lcom/anagh/openliquid/internal/g1;->b:Z

    const/4 v5, 0x0

    .line 39
    iput-boolean v5, v2, Lcom/anagh/openliquid/internal/g1;->w:Z

    const/4 v6, 0x1

    .line 40
    iput-boolean v6, v2, Lcom/anagh/openliquid/internal/g1;->x:Z

    .line 41
    iput v5, v2, Lcom/anagh/openliquid/internal/g1;->y:I

    .line 42
    iput-object v1, v2, Lcom/anagh/openliquid/internal/g1;->v:Landroid/content/Context;

    .line 43
    new-instance v7, Lw3/k0;

    invoke-direct {v7, v1}, Lw3/k0;-><init>(Landroid/content/Context;)V

    iput-object v7, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 44
    const-string v7, "window"

    invoke-virtual {v1, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/view/WindowManager;

    iput-object v7, v2, Lcom/anagh/openliquid/internal/g1;->u:Landroid/view/WindowManager;

    .line 45
    :try_start_0
    new-instance v8, Landroid/graphics/Point;

    invoke-direct {v8}, Landroid/graphics/Point;-><init>()V

    .line 46
    new-instance v9, Landroid/graphics/Point;

    invoke-direct {v9}, Landroid/graphics/Point;-><init>()V

    .line 47
    new-instance v10, Landroid/util/DisplayMetrics;

    invoke-direct {v10}, Landroid/util/DisplayMetrics;-><init>()V

    .line 48
    invoke-interface {v7}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v11

    invoke-virtual {v11, v10}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    .line 49
    iget v11, v10, Landroid/util/DisplayMetrics;->widthPixels:I

    iput v11, v8, Landroid/graphics/Point;->x:I

    .line 50
    iget v10, v10, Landroid/util/DisplayMetrics;->heightPixels:I

    iput v10, v8, Landroid/graphics/Point;->y:I

    .line 51
    invoke-interface {v7}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v7

    invoke-virtual {v7, v9}, Landroid/view/Display;->getSize(Landroid/graphics/Point;)V

    .line 52
    iget v7, v8, Landroid/graphics/Point;->y:I

    iget v10, v9, Landroid/graphics/Point;->y:I

    if-le v7, v10, :cond_0

    :goto_0
    const/4 v7, 0x1

    goto :goto_3

    .line 53
    :cond_0
    iget v7, v8, Landroid/graphics/Point;->x:I

    iget v8, v9, Landroid/graphics/Point;->x:I

    if-le v7, v8, :cond_1

    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const-string v8, "config_showNavigationBar"

    const-string v9, "bool"

    invoke-virtual {v7, v8, v9, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v7

    if-lez v7, :cond_2

    .line 55
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v8

    goto :goto_1

    :catchall_0
    nop

    goto :goto_2

    :cond_2
    :goto_1
    if-lez v7, :cond_3

    .line 56
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v7, :cond_3

    goto :goto_0

    :cond_3
    :goto_2
    const/4 v7, 0x0

    .line 57
    :goto_3
    iput-boolean v7, v2, Lcom/anagh/openliquid/internal/g1;->w:Z

    if-eqz v7, :cond_4

    .line 58
    sget-boolean v8, Lcom/anagh/openliquid/internal/f3;->l:Z

    .line 59
    :cond_4
    iget-object v8, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 60
    iget-object v8, v8, Lw3/k0;->a:Landroid/content/SharedPreferences;

    .line 61
    const-string v9, "hide_navigation"

    invoke-interface {v8, v9, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v8

    .line 62
    iput-boolean v8, v2, Lcom/anagh/openliquid/internal/g1;->x:Z

    if-eqz v7, :cond_6

    .line 63
    iget-object v8, v2, Lcom/anagh/openliquid/internal/g1;->v:Landroid/content/Context;

    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v9

    .line 64
    const-string v10, "dimen"

    const-string v11, "navigation_bar_height"

    invoke-virtual {v9, v11, v10, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    if-lez v4, :cond_5

    .line 65
    invoke-virtual {v9, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    goto :goto_4

    .line 66
    :cond_5
    invoke-virtual {v8}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    const v8, 0x7f0702d8

    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v4

    goto :goto_4

    :cond_6
    const/4 v4, 0x0

    .line 67
    :goto_4
    iput v4, v2, Lcom/anagh/openliquid/internal/g1;->y:I

    .line 68
    iget-object v4, v2, Lcom/anagh/openliquid/internal/g1;->v:Landroid/content/Context;

    const-string v8, "activity"

    invoke-virtual {v4, v8}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/app/ActivityManager;

    .line 69
    sget-boolean v8, Lcom/anagh/openliquid/internal/f3;->l:Z

    if-eqz v8, :cond_7

    if-eqz v4, :cond_8

    .line 70
    invoke-virtual {v4}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    move-result v4

    if-eqz v4, :cond_8

    .line 71
    :cond_7
    iget-object v4, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    const-string v8, "notFirstRunning"

    invoke-virtual {v4, v8}, Lw3/k0;->b(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_8

    .line 72
    iget-object v4, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    invoke-virtual {v4, v8, v6}, Lw3/k0;->g(Ljava/lang/String;Z)V

    .line 73
    iget-object v4, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    const-string v8, "preference_blur_widget"

    invoke-virtual {v4, v8, v5}, Lw3/k0;->g(Ljava/lang/String;Z)V

    .line 74
    :cond_8
    iget-object v4, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 75
    iget-object v4, v4, Lw3/k0;->a:Landroid/content/SharedPreferences;

    .line 76
    const-string v8, "use_grid_size"

    invoke-interface {v4, v8, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    .line 77
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v8

    .line 78
    new-instance v9, Landroid/util/TypedValue;

    invoke-direct {v9}, Landroid/util/TypedValue;-><init>()V

    const v10, 0x7f070132

    .line 79
    invoke-virtual {v8, v10, v9, v6}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 80
    invoke-virtual {v9}, Landroid/util/TypedValue;->getFloat()F

    move-result v8

    .line 81
    invoke-static {v1}, Lcom/anagh/openliquid/internal/b0;->j(Landroid/content/Context;)Z

    move-result v9

    .line 82
    iget-object v10, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 83
    iget-object v10, v10, Lw3/k0;->a:Landroid/content/SharedPreferences;

    .line 84
    const-string v11, "icon_padding_edge_progress"

    invoke-interface {v10, v11, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    const/4 v11, 0x0

    if-ltz v10, :cond_a

    const/16 v12, 0x14

    .line 85
    invoke-static {v12, v10}, Ljava/lang/Math;->min(II)I

    move-result v10

    .line 86
    invoke-static {v5, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    const/high16 v12, 0x42c80000    # 100.0f

    div-float v12, v8, v12

    const/16 v13, 0xa

    if-ge v10, v13, :cond_9

    sub-int/2addr v13, v10

    int-to-float v10, v13

    mul-float v10, v10, v12

    sub-float/2addr v8, v10

    goto :goto_5

    :cond_9
    sub-int/2addr v10, v13

    int-to-float v10, v10

    mul-float v10, v10, v12

    add-float/2addr v8, v10

    .line 87
    :goto_5
    iput v8, v2, Lcom/anagh/openliquid/internal/g1;->a:F

    goto :goto_6

    .line 88
    :cond_a
    iget-object v10, v2, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 89
    iget-object v10, v10, Lw3/k0;->a:Landroid/content/SharedPreferences;

    .line 90
    const-string v12, "icon_padding_edge"

    invoke-interface {v10, v12, v11}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result v10

    cmpl-float v12, v10, v11

    if-lez v12, :cond_c

    if-eqz v9, :cond_b

    const v12, 0x3f933333    # 1.15f

    mul-float v8, v8, v12

    .line 91
    invoke-static {v10, v8}, Ljava/lang/Math;->min(FF)F

    move-result v10

    :cond_b
    iput v10, v2, Lcom/anagh/openliquid/internal/g1;->a:F

    goto :goto_6

    .line 92
    :cond_c
    iput v8, v2, Lcom/anagh/openliquid/internal/g1;->a:F

    .line 93
    :goto_6
    iget-object v8, v2, Lcom/anagh/openliquid/internal/g1;->u:Landroid/view/WindowManager;

    invoke-interface {v8}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v8

    .line 94
    new-instance v10, Landroid/util/DisplayMetrics;

    invoke-direct {v10}, Landroid/util/DisplayMetrics;-><init>()V

    .line 95
    invoke-virtual {v8, v10}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    const/4 v12, -0x1

    .line 96
    new-instance v3, Landroid/graphics/Point;

    invoke-direct {v3}, Landroid/graphics/Point;-><init>()V

    move v13, v4

    .line 97
    new-instance v4, Landroid/graphics/Point;

    invoke-direct {v4}, Landroid/graphics/Point;-><init>()V

    .line 98
    invoke-virtual {v8, v3, v4}, Landroid/view/Display;->getCurrentSizeRange(Landroid/graphics/Point;Landroid/graphics/Point;)V

    .line 99
    iget v8, v3, Landroid/graphics/Point;->x:I

    iget v14, v3, Landroid/graphics/Point;->y:I

    invoke-static {v8, v14}, Ljava/lang/Math;->min(II)I

    move-result v8

    .line 100
    iget v14, v10, Landroid/util/DisplayMetrics;->densityDpi:I

    int-to-float v14, v14

    const/high16 v15, 0x43200000    # 160.0f

    div-float/2addr v14, v15

    int-to-float v8, v8

    div-float/2addr v8, v14

    .line 101
    iput v8, v2, Lcom/anagh/openliquid/internal/g1;->s:F

    .line 102
    iget v14, v4, Landroid/graphics/Point;->x:I

    iget v0, v4, Landroid/graphics/Point;->y:I

    invoke-static {v14, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 103
    iget v14, v10, Landroid/util/DisplayMetrics;->densityDpi:I

    int-to-float v14, v14

    div-float/2addr v14, v15

    int-to-float v0, v0

    div-float/2addr v0, v14

    .line 104
    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->t:F

    div-float v14, v0, v8

    const v16, 0x3feccccd    # 1.85f

    cmpl-float v14, v14, v16

    if-gtz v14, :cond_e

    div-float v14, v8, v0

    cmpl-float v14, v14, v16

    if-lez v14, :cond_d

    goto :goto_8

    :cond_d
    const/4 v14, 0x0

    :goto_7
    const/16 v16, 0x1

    goto :goto_9

    :cond_e
    :goto_8
    const/4 v14, 0x1

    goto :goto_7

    .line 105
    :goto_9
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 106
    new-instance v17, Lcom/anagh/openliquid/internal/g1;

    const/16 v31, 0x5

    if-eqz v13, :cond_f

    move/from16 v21, v13

    :goto_a
    const/16 v32, -0x1

    goto :goto_b

    :cond_f
    const/16 v21, 0x5

    goto :goto_a

    .line 107
    :goto_b
    iget-boolean v12, v2, Lcom/anagh/openliquid/internal/g1;->b:Z

    const/16 v33, 0x4

    if-eqz v12, :cond_10

    const/16 v28, 0x4

    goto :goto_c

    :cond_10
    const/16 v28, 0x5

    :goto_c
    const/high16 v34, 0x42600000    # 56.0f

    const/high16 v35, 0x42680000    # 58.0f

    if-eqz v12, :cond_11

    const/high16 v29, 0x42680000    # 58.0f

    goto :goto_d

    :cond_11
    const/high16 v29, 0x42600000    # 56.0f

    .line 108
    :goto_d
    invoke-static {}, Lcom/anagh/openliquid/internal/g1;->a()Z

    move-result v18

    const v36, 0x7f150009

    const v37, 0x7f15000a

    if-eqz v18, :cond_12

    const v30, 0x7f15000a

    goto :goto_e

    :cond_12
    const v30, 0x7f150009

    :goto_e
    const/16 v24, 0x3

    const/16 v25, 0x4

    const-string v18, "Nexus 4 296"

    const/high16 v19, 0x43940000    # 296.0f

    const v20, 0x43f5aa3d

    const/16 v22, 0x4

    const/16 v23, 0x3

    const/high16 v26, 0x42680000    # 58.0f

    const/high16 v27, 0x41300000    # 11.0f

    invoke-direct/range {v17 .. v30}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v15, v17

    const/high16 v18, 0x43200000    # 160.0f

    .line 109
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 110
    new-instance v38, Lcom/anagh/openliquid/internal/g1;

    if-eqz v13, :cond_13

    move/from16 v42, v13

    goto :goto_f

    :cond_13
    const/16 v42, 0x5

    :goto_f
    if-eqz v12, :cond_14

    const/16 v49, 0x4

    goto :goto_10

    :cond_14
    const/16 v49, 0x5

    :goto_10
    if-eqz v12, :cond_15

    const/high16 v50, 0x42680000    # 58.0f

    goto :goto_11

    :cond_15
    const/high16 v50, 0x42600000    # 56.0f

    .line 111
    :goto_11
    invoke-static {}, Lcom/anagh/openliquid/internal/g1;->a()Z

    move-result v15

    if-eqz v15, :cond_16

    const v51, 0x7f15000a

    goto :goto_12

    :cond_16
    const v51, 0x7f150009

    :goto_12
    const/16 v45, 0x3

    const/16 v46, 0x4

    const-string v39, "Nexus 4 359"

    const v40, 0x43b38000    # 359.0f

    const v41, 0x440dc000    # 567.0f

    const/16 v43, 0x4

    const/16 v44, 0x3

    const/high16 v47, 0x42680000    # 58.0f

    const/high16 v48, 0x41300000    # 11.0f

    invoke-direct/range {v38 .. v51}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v15, v38

    .line 112
    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    new-instance v38, Lcom/anagh/openliquid/internal/g1;

    if-eqz v13, :cond_17

    move/from16 v42, v13

    goto :goto_14

    :cond_17
    if-nez v7, :cond_19

    if-nez v14, :cond_18

    goto :goto_13

    :cond_18
    const/16 v42, 0x6

    goto :goto_14

    :cond_19
    :goto_13
    const/16 v42, 0x5

    :goto_14
    if-eqz v12, :cond_1a

    const/16 v49, 0x4

    goto :goto_15

    :cond_1a
    const/16 v49, 0x5

    :goto_15
    if-eqz v12, :cond_1b

    const/high16 v50, 0x42680000    # 58.0f

    goto :goto_16

    :cond_1b
    const/high16 v50, 0x42600000    # 56.0f

    .line 114
    :goto_16
    invoke-static {}, Lcom/anagh/openliquid/internal/g1;->a()Z

    move-result v17

    const v19, 0x7f15000b

    const v20, 0x7f15000c

    if-eqz v17, :cond_1e

    if-nez v7, :cond_1d

    if-nez v14, :cond_1c

    goto :goto_17

    :cond_1c
    const v51, 0x7f15000c

    goto :goto_19

    :cond_1d
    :goto_17
    const v51, 0x7f15000a

    goto :goto_19

    :cond_1e
    if-nez v7, :cond_20

    if-nez v14, :cond_1f

    goto :goto_18

    :cond_1f
    const v51, 0x7f15000b

    goto :goto_19

    :cond_20
    :goto_18
    const v51, 0x7f150009

    :goto_19
    const/16 v45, 0x3

    const/16 v46, 0x4

    .line 115
    const-string v39, "Nexus 5"

    const v40, 0x43a78000    # 335.0f

    const v41, 0x440dc000    # 567.0f

    const/16 v43, 0x4

    const/16 v44, 0x3

    const/high16 v47, 0x42680000    # 58.0f

    const/high16 v48, 0x41300000    # 11.0f

    invoke-direct/range {v38 .. v51}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v7, v38

    .line 116
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 117
    new-instance v38, Lcom/anagh/openliquid/internal/g1;

    if-eqz v13, :cond_21

    move/from16 v42, v13

    goto :goto_1a

    :cond_21
    const/16 v42, 0x6

    :goto_1a
    if-eqz v12, :cond_22

    const/16 v49, 0x4

    goto :goto_1b

    :cond_22
    const/16 v49, 0x5

    .line 118
    :goto_1b
    invoke-static {}, Lcom/anagh/openliquid/internal/g1;->a()Z

    move-result v7

    if-eqz v7, :cond_23

    const v51, 0x7f15000c

    goto :goto_1c

    :cond_23
    const v51, 0x7f15000b

    :goto_1c
    const/16 v46, 0x4

    const/high16 v47, 0x42700000    # 60.0f

    const-string v39, "Large Phone"

    const/high16 v40, 0x43cb0000    # 406.0f

    const v41, 0x442d8000    # 694.0f

    const/16 v43, 0x4

    const/16 v44, 0x3

    const/16 v45, 0x3

    const/high16 v48, 0x41200000    # 10.0f

    const/high16 v50, 0x42700000    # 60.0f

    invoke-direct/range {v38 .. v51}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v7, v38

    .line 119
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    new-instance v38, Lcom/anagh/openliquid/internal/g1;

    if-eqz v13, :cond_24

    move/from16 v42, v13

    goto :goto_1d

    :cond_24
    const/16 v42, 0x6

    :goto_1d
    if-eqz v12, :cond_25

    const/16 v49, 0x4

    goto :goto_1e

    :cond_25
    const/16 v49, 0x5

    .line 121
    :goto_1e
    invoke-static {}, Lcom/anagh/openliquid/internal/g1;->a()Z

    move-result v7

    if-eqz v7, :cond_26

    const v51, 0x7f15000c

    goto :goto_1f

    :cond_26
    const v51, 0x7f15000b

    :goto_1f
    const/16 v46, 0x4

    const/high16 v47, 0x42700000    # 60.0f

    const-string v39, "New Large Phone"

    const/high16 v40, 0x43e10000    # 450.0f

    const v41, 0x446d8000    # 950.0f

    const/16 v43, 0x4

    const/16 v44, 0x3

    const/16 v45, 0x3

    const/high16 v48, 0x41200000    # 10.0f

    const/high16 v50, 0x42700000    # 60.0f

    invoke-direct/range {v38 .. v51}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v7, v38

    .line 122
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 123
    new-instance v38, Lcom/anagh/openliquid/internal/g1;

    if-eqz v13, :cond_27

    move/from16 v42, v13

    goto :goto_20

    :cond_27
    const/16 v42, 0x5

    :goto_20
    if-eqz v12, :cond_28

    const/16 v49, 0x4

    goto :goto_21

    :cond_28
    const/16 v49, 0x5

    .line 124
    :goto_21
    invoke-static {}, Lcom/anagh/openliquid/internal/g1;->a()Z

    move-result v7

    if-eqz v7, :cond_29

    const v51, 0x7f15000a

    goto :goto_22

    :cond_29
    const v51, 0x7f150009

    :goto_22
    const/16 v46, 0x4

    const/high16 v47, 0x42700000    # 60.0f

    const-string v39, "Tablet"

    const v40, 0x440fc000    # 575.0f

    const/high16 v41, 0x44620000    # 904.0f

    const/16 v43, 0x4

    const/16 v44, 0x3

    const/16 v45, 0x3

    const/high16 v48, 0x41200000    # 10.0f

    const/high16 v50, 0x42700000    # 60.0f

    invoke-direct/range {v38 .. v51}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v7, v38

    .line 125
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    new-instance v7, Lcom/anagh/openliquid/internal/f1;

    invoke-direct {v7, v2, v8, v0}, Lcom/anagh/openliquid/internal/f1;-><init>(Lcom/anagh/openliquid/internal/g1;FF)V

    invoke-static {v6, v7}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 127
    iget v0, v2, Lcom/anagh/openliquid/internal/g1;->s:F

    iget v7, v2, Lcom/anagh/openliquid/internal/g1;->t:F

    .line 128
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/anagh/openliquid/internal/g1;

    .line 129
    iget v12, v8, Lcom/anagh/openliquid/internal/g1;->s:F

    iget v13, v8, Lcom/anagh/openliquid/internal/g1;->t:F

    sub-float/2addr v12, v0

    const/4 v14, 0x0

    float-to-double v11, v12

    sub-float/2addr v13, v7

    const/16 v19, 0x0

    float-to-double v14, v13

    .line 130
    invoke-static {v11, v12, v14, v15}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v11

    double-to-float v11, v11

    cmpl-float v11, v11, v19

    if-nez v11, :cond_2a

    move-object v5, v3

    move-object/from16 v22, v4

    :goto_23
    const/4 v0, 0x0

    goto/16 :goto_26

    .line 131
    :cond_2a
    new-instance v8, Lcom/anagh/openliquid/internal/g1;

    invoke-direct {v8}, Lcom/anagh/openliquid/internal/g1;-><init>()V

    const/4 v11, 0x0

    const/4 v12, 0x0

    .line 132
    :goto_24
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v13

    if-ge v11, v13, :cond_2c

    int-to-float v13, v11

    const/high16 v14, 0x40400000    # 3.0f

    cmpg-float v13, v13, v14

    if-gez v13, :cond_2c

    .line 133
    new-instance v33, Lcom/anagh/openliquid/internal/g1;

    invoke-virtual {v6, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/anagh/openliquid/internal/g1;

    .line 134
    iget-object v14, v13, Lcom/anagh/openliquid/internal/g1;->m:Ljava/lang/String;

    iget v15, v13, Lcom/anagh/openliquid/internal/g1;->g:F

    iget v5, v13, Lcom/anagh/openliquid/internal/g1;->j:F

    move/from16 v21, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->o:F

    move/from16 v45, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->p:I

    move/from16 v46, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->s:F

    move/from16 v35, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->t:F

    move/from16 v36, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->c:I

    move/from16 v37, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->d:I

    move/from16 v38, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->e:I

    move/from16 v39, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->f:I

    move/from16 v40, v0

    iget v0, v13, Lcom/anagh/openliquid/internal/g1;->n:I

    iget v13, v13, Lcom/anagh/openliquid/internal/g1;->k:I

    move/from16 v41, v0

    move/from16 v43, v5

    move/from16 v44, v13

    move-object/from16 v34, v14

    move/from16 v42, v15

    invoke-direct/range {v33 .. v46}, Lcom/anagh/openliquid/internal/g1;-><init>(Ljava/lang/String;FFIIIIIFFIFI)V

    move-object/from16 v0, v33

    .line 135
    iget v5, v0, Lcom/anagh/openliquid/internal/g1;->s:F

    iget v13, v0, Lcom/anagh/openliquid/internal/g1;->t:F

    sub-float v5, v5, v21

    float-to-double v14, v5

    sub-float/2addr v13, v7

    move-object v5, v3

    move-object/from16 v22, v4

    float-to-double v3, v13

    .line 136
    invoke-static {v14, v15, v3, v4}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v3

    double-to-float v3, v3

    const/4 v14, 0x0

    .line 137
    invoke-static {v3, v14}, Ljava/lang/Float;->compare(FF)I

    move-result v4

    if-nez v4, :cond_2b

    const/high16 v3, 0x7f800000    # Float.POSITIVE_INFINITY

    move/from16 v23, v11

    move/from16 v24, v12

    goto :goto_25

    :cond_2b
    const v4, 0x47c35000    # 100000.0f

    float-to-double v14, v4

    float-to-double v3, v3

    const/high16 v13, 0x40a00000    # 5.0f

    move/from16 v23, v11

    move/from16 v24, v12

    float-to-double v11, v13

    .line 138
    invoke-static {v3, v4, v11, v12}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    div-double/2addr v14, v3

    double-to-float v3, v14

    :goto_25
    add-float v12, v24, v3

    .line 139
    iget v4, v0, Lcom/anagh/openliquid/internal/g1;->g:F

    mul-float v4, v4, v3

    iput v4, v0, Lcom/anagh/openliquid/internal/g1;->g:F

    .line 140
    iget v11, v0, Lcom/anagh/openliquid/internal/g1;->j:F

    mul-float v11, v11, v3

    iput v11, v0, Lcom/anagh/openliquid/internal/g1;->j:F

    .line 141
    iget v13, v0, Lcom/anagh/openliquid/internal/g1;->o:F

    mul-float v13, v13, v3

    iput v13, v0, Lcom/anagh/openliquid/internal/g1;->o:F

    .line 142
    iget v0, v8, Lcom/anagh/openliquid/internal/g1;->g:F

    add-float/2addr v0, v4

    iput v0, v8, Lcom/anagh/openliquid/internal/g1;->g:F

    .line 143
    iget v0, v8, Lcom/anagh/openliquid/internal/g1;->j:F

    add-float/2addr v0, v11

    iput v0, v8, Lcom/anagh/openliquid/internal/g1;->j:F

    .line 144
    iget v0, v8, Lcom/anagh/openliquid/internal/g1;->o:F

    add-float/2addr v0, v13

    iput v0, v8, Lcom/anagh/openliquid/internal/g1;->o:F

    add-int/lit8 v11, v23, 0x1

    move-object v3, v5

    move/from16 v0, v21

    move-object/from16 v4, v22

    const/4 v5, 0x0

    const/16 v19, 0x0

    goto/16 :goto_24

    :cond_2c
    move-object v5, v3

    move-object/from16 v22, v4

    move/from16 v24, v12

    const/high16 v0, 0x3f800000    # 1.0f

    div-float v0, v0, v24

    .line 145
    iget v3, v8, Lcom/anagh/openliquid/internal/g1;->g:F

    mul-float v3, v3, v0

    iput v3, v8, Lcom/anagh/openliquid/internal/g1;->g:F

    .line 146
    iget v3, v8, Lcom/anagh/openliquid/internal/g1;->j:F

    mul-float v3, v3, v0

    iput v3, v8, Lcom/anagh/openliquid/internal/g1;->j:F

    .line 147
    iget v3, v8, Lcom/anagh/openliquid/internal/g1;->o:F

    mul-float v3, v3, v0

    iput v3, v8, Lcom/anagh/openliquid/internal/g1;->o:F

    goto/16 :goto_23

    .line 148
    :goto_26
    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/anagh/openliquid/internal/g1;

    .line 149
    iget-object v0, v3, Lcom/anagh/openliquid/internal/g1;->m:Ljava/lang/String;

    .line 150
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->c:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 151
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->d:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 152
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->k:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->k:I

    .line 153
    div-int/lit8 v0, v0, 0x2

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->l:I

    .line 154
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->p:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->p:I

    .line 155
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->e:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->e:I

    .line 156
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->f:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->f:I

    .line 157
    iget v0, v3, Lcom/anagh/openliquid/internal/g1;->n:I

    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->n:I

    .line 158
    invoke-static {v1}, Ll3/f;->n(Landroid/content/Context;)[I

    move-result-object v0

    const/16 v20, 0x0

    .line 159
    aget v3, v0, v20

    aget v4, v0, v16

    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v6

    .line 160
    aget v3, v0, v20

    aget v0, v0, v16

    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    .line 161
    iput v6, v2, Lcom/anagh/openliquid/internal/g1;->z:I

    .line 162
    iput v0, v2, Lcom/anagh/openliquid/internal/g1;->A:I

    .line 163
    iget v3, v10, Landroid/util/DisplayMetrics;->densityDpi:I

    iput v3, v2, Lcom/anagh/openliquid/internal/g1;->B:I

    .line 164
    iput-boolean v9, v2, Lcom/anagh/openliquid/internal/g1;->C:Z

    .line 165
    iget v3, v8, Lcom/anagh/openliquid/internal/g1;->g:F

    iput v3, v2, Lcom/anagh/openliquid/internal/g1;->g:F

    .line 166
    invoke-static {v6, v0}, Ljava/lang/Math;->min(II)I

    move-result v3

    int-to-float v3, v3

    const/high16 v4, 0x40800000    # 4.0f

    div-float/2addr v3, v4

    iget v4, v2, Lcom/anagh/openliquid/internal/g1;->a:F

    mul-float v3, v3, v4

    float-to-int v3, v3

    iput v3, v2, Lcom/anagh/openliquid/internal/g1;->h:I

    .line 167
    iget v4, v8, Lcom/anagh/openliquid/internal/g1;->j:F

    iput v4, v2, Lcom/anagh/openliquid/internal/g1;->j:F

    .line 168
    iget v4, v8, Lcom/anagh/openliquid/internal/g1;->o:F

    iput v4, v2, Lcom/anagh/openliquid/internal/g1;->o:F

    const/4 v4, 0x7

    .line 169
    new-array v4, v4, [I

    fill-array-data v4, :array_0

    const/16 v7, 0x280

    const/4 v15, 0x6

    :goto_27
    if-ltz v15, :cond_2e

    .line 170
    aget v8, v4, v15

    int-to-float v9, v8

    const/high16 v10, 0x42400000    # 48.0f

    mul-float v9, v9, v10

    div-float v9, v9, v18

    int-to-float v10, v3

    cmpl-float v9, v9, v10

    if-ltz v9, :cond_2d

    move v7, v8

    :cond_2d
    add-int/lit8 v15, v15, -0x1

    goto :goto_27

    .line 171
    :cond_2e
    iput v7, v2, Lcom/anagh/openliquid/internal/g1;->i:I

    move-object v3, v5

    move v5, v0

    .line 172
    new-instance v0, Lcom/anagh/openliquid/internal/b0;

    const/4 v7, 0x1

    move-object/from16 v4, v22

    invoke-direct/range {v0 .. v7}, Lcom/anagh/openliquid/internal/b0;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/g1;Landroid/graphics/Point;Landroid/graphics/Point;IIZ)V

    move/from16 v52, v6

    move v6, v5

    move/from16 v5, v52

    iput-object v0, v2, Lcom/anagh/openliquid/internal/g1;->q:Lcom/anagh/openliquid/internal/b0;

    .line 173
    new-instance v0, Lcom/anagh/openliquid/internal/b0;

    const/4 v7, 0x0

    move-object/from16 v1, p1

    invoke-direct/range {v0 .. v7}, Lcom/anagh/openliquid/internal/b0;-><init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/g1;Landroid/graphics/Point;Landroid/graphics/Point;IIZ)V

    iput-object v0, v2, Lcom/anagh/openliquid/internal/g1;->r:Lcom/anagh/openliquid/internal/b0;

    return-void

    nop

    :array_0
    .array-data 4
        0x78
        0xa0
        0xd5
        0xf0
        0x140
        0x1e0
        0x280
    .end array-data
.end method

.method public constructor <init>(Ljava/lang/String;FFIIIIIFFIFI)V
    .locals 3

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x3f19999a    # 0.6f

    .line 12
    iput v0, p0, Lcom/anagh/openliquid/internal/g1;->a:F

    .line 13
    sget-boolean v0, Lcom/anagh/openliquid/internal/A2;->b:Z

    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/g1;->b:Z

    const/4 v1, 0x0

    .line 14
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/g1;->w:Z

    const/4 v2, 0x1

    .line 15
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/g1;->x:Z

    .line 16
    iput v1, p0, Lcom/anagh/openliquid/internal/g1;->y:I

    if-nez v0, :cond_1

    .line 17
    rem-int/lit8 v0, p11, 0x2

    if-eqz v0, :cond_0

    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "All Device Profiles must have an odd number of hotseat spaces"

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_1
    :goto_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/g1;->m:Ljava/lang/String;

    .line 20
    iput p2, p0, Lcom/anagh/openliquid/internal/g1;->s:F

    .line 21
    iput p3, p0, Lcom/anagh/openliquid/internal/g1;->t:F

    .line 22
    iput p4, p0, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 23
    iput p5, p0, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 24
    iput p6, p0, Lcom/anagh/openliquid/internal/g1;->e:I

    .line 25
    iput p7, p0, Lcom/anagh/openliquid/internal/g1;->f:I

    .line 26
    iput p8, p0, Lcom/anagh/openliquid/internal/g1;->n:I

    .line 27
    iput p9, p0, Lcom/anagh/openliquid/internal/g1;->g:F

    .line 28
    iput p10, p0, Lcom/anagh/openliquid/internal/g1;->j:F

    .line 29
    iput p11, p0, Lcom/anagh/openliquid/internal/g1;->k:I

    .line 30
    iput p12, p0, Lcom/anagh/openliquid/internal/g1;->o:F

    move/from16 p1, p13

    .line 31
    iput p1, p0, Lcom/anagh/openliquid/internal/g1;->p:I

    .line 32
    iput v1, p0, Lcom/anagh/openliquid/internal/g1;->z:I

    .line 33
    iput v1, p0, Lcom/anagh/openliquid/internal/g1;->A:I

    .line 34
    iput v1, p0, Lcom/anagh/openliquid/internal/g1;->B:I

    .line 35
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/g1;->C:Z

    return-void
.end method

.method public static a()Z
    .locals 2

    .line 1
    :try_start_0
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "samsung"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return v0

    .line 14
    :catchall_0
    const/4 v0, 0x0

    .line 15
    return v0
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

.method public static c(Landroid/content/Context;)I
    .locals 15

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x6

    .line 3
    const/4 v2, 0x5

    .line 4
    :try_start_0
    const-string v3, "window"

    .line 5
    .line 6
    invoke-virtual {p0, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    check-cast v3, Landroid/view/WindowManager;

    .line 11
    .line 12
    if-nez v3, :cond_0

    .line 13
    .line 14
    goto/16 :goto_5

    .line 15
    .line 16
    :cond_0
    invoke-interface {v3}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_1
    new-instance v4, Landroid/util/DisplayMetrics;

    .line 25
    .line 26
    invoke-direct {v4}, Landroid/util/DisplayMetrics;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v3, v4}, Landroid/view/Display;->getMetrics(Landroid/util/DisplayMetrics;)V

    .line 30
    .line 31
    .line 32
    new-instance v5, Landroid/graphics/Point;

    .line 33
    .line 34
    invoke-direct {v5}, Landroid/graphics/Point;-><init>()V

    .line 35
    .line 36
    .line 37
    new-instance v6, Landroid/graphics/Point;

    .line 38
    .line 39
    invoke-direct {v6}, Landroid/graphics/Point;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v3, v5, v6}, Landroid/view/Display;->getCurrentSizeRange(Landroid/graphics/Point;Landroid/graphics/Point;)V

    .line 43
    .line 44
    .line 45
    iget v3, v5, Landroid/graphics/Point;->x:I

    .line 46
    .line 47
    iget v5, v5, Landroid/graphics/Point;->y:I

    .line 48
    .line 49
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    sget-object v5, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 54
    .line 55
    iget v5, v4, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 56
    .line 57
    int-to-float v5, v5

    .line 58
    const/high16 v7, 0x43200000    # 160.0f

    .line 59
    .line 60
    div-float/2addr v5, v7

    .line 61
    int-to-float v3, v3

    .line 62
    div-float/2addr v3, v5

    .line 63
    iget v5, v6, Landroid/graphics/Point;->x:I

    .line 64
    .line 65
    iget v6, v6, Landroid/graphics/Point;->y:I

    .line 66
    .line 67
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 68
    .line 69
    .line 70
    move-result v5

    .line 71
    iget v4, v4, Landroid/util/DisplayMetrics;->densityDpi:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 72
    .line 73
    int-to-float v4, v4

    .line 74
    div-float/2addr v4, v7

    .line 75
    int-to-float v5, v5

    .line 76
    div-float/2addr v5, v4

    .line 77
    const/4 v4, 0x0

    .line 78
    cmpg-float v6, v3, v4

    .line 79
    .line 80
    if-lez v6, :cond_9

    .line 81
    .line 82
    cmpg-float v4, v5, v4

    .line 83
    .line 84
    if-gtz v4, :cond_2

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_2
    div-float v4, v5, v3

    .line 88
    .line 89
    const v6, 0x3feccccd    # 1.85f

    .line 90
    .line 91
    .line 92
    const/4 v7, 0x0

    .line 93
    cmpl-float v4, v4, v6

    .line 94
    .line 95
    if-gtz v4, :cond_3

    .line 96
    .line 97
    div-float v4, v3, v5

    .line 98
    .line 99
    cmpl-float v4, v4, v6

    .line 100
    .line 101
    if-gtz v4, :cond_3

    .line 102
    .line 103
    const/4 v4, 0x1

    .line 104
    goto :goto_0

    .line 105
    :cond_3
    const/4 v4, 0x0

    .line 106
    :goto_0
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    const-string v6, "config_showNavigationBar"

    .line 111
    .line 112
    const-string v8, "bool"

    .line 113
    .line 114
    const-string v9, "android"

    .line 115
    .line 116
    invoke-virtual {p0, v6, v8, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    if-lez v6, :cond_4

    .line 121
    .line 122
    invoke-virtual {p0, v6}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 123
    .line 124
    .line 125
    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 126
    if-eqz p0, :cond_4

    .line 127
    .line 128
    const/4 p0, 0x1

    .line 129
    goto :goto_1

    .line 130
    :catchall_0
    :cond_4
    const/4 p0, 0x0

    .line 131
    :goto_1
    :try_start_2
    new-array v6, v1, [F

    .line 132
    .line 133
    fill-array-data v6, :array_0

    .line 134
    .line 135
    .line 136
    new-array v8, v1, [F

    .line 137
    .line 138
    fill-array-data v8, :array_1

    .line 139
    .line 140
    .line 141
    if-nez p0, :cond_6

    .line 142
    .line 143
    if-eqz v4, :cond_5

    .line 144
    .line 145
    goto :goto_2

    .line 146
    :cond_5
    const/4 v11, 0x6

    .line 147
    goto :goto_3

    .line 148
    :cond_6
    :goto_2
    const/4 v11, 0x5

    .line 149
    :goto_3
    const/4 v12, 0x6

    .line 150
    const/4 v13, 0x6

    .line 151
    const/4 v14, 0x5

    .line 152
    const/4 v9, 0x5

    .line 153
    const/4 v10, 0x5

    .line 154
    filled-new-array/range {v9 .. v14}, [I

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 159
    .line 160
    .line 161
    const/4 v9, 0x0

    .line 162
    :goto_4
    if-ge v7, v1, :cond_8

    .line 163
    .line 164
    aget v10, v6, v7

    .line 165
    .line 166
    sub-float/2addr v10, v3

    .line 167
    float-to-double v10, v10

    .line 168
    aget v12, v8, v7

    .line 169
    .line 170
    sub-float/2addr v12, v5

    .line 171
    float-to-double v12, v12

    .line 172
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->hypot(DD)D

    .line 173
    .line 174
    .line 175
    move-result-wide v10

    .line 176
    double-to-float v10, v10

    .line 177
    cmpg-float v11, v10, v4

    .line 178
    .line 179
    if-gez v11, :cond_7

    .line 180
    .line 181
    move v9, v7

    .line 182
    move v4, v10

    .line 183
    :cond_7
    add-int/2addr v7, v0

    .line 184
    goto :goto_4

    .line 185
    :cond_8
    aget p0, p0, v9
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 186
    .line 187
    return p0

    .line 188
    :catchall_1
    :cond_9
    :goto_5
    return v2

    .line 189
    :array_0
    .array-data 4
        0x43940000    # 296.0f
        0x43b38000    # 359.0f
        0x43a78000    # 335.0f
        0x43cb0000    # 406.0f
        0x43e10000    # 450.0f
        0x440fc000    # 575.0f
    .end array-data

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
    :array_1
    .array-data 4
        0x43f5aa3d
        0x440dc000    # 567.0f
        0x440dc000    # 567.0f
        0x442d8000    # 694.0f
        0x446d8000    # 950.0f
        0x44620000    # 904.0f
    .end array-data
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
.end method


# virtual methods
.method public final b(Lcom/anagh/openliquid/internal/Launcher;)Z
    .locals 6

    .line 1
    invoke-static {p1}, Ll3/f;->n(Landroid/content/Context;)[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    aget v2, v0, v1

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    aget v4, v0, v3

    .line 10
    .line 11
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    aget v4, v0, v1

    .line 16
    .line 17
    aget v0, v0, v3

    .line 18
    .line 19
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    iget v4, v4, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 32
    .line 33
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->j(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget v5, p0, Lcom/anagh/openliquid/internal/g1;->z:I

    .line 38
    .line 39
    sub-int/2addr v2, v5

    .line 40
    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    const/4 v5, 0x4

    .line 45
    if-gt v2, v5, :cond_1

    .line 46
    .line 47
    iget v2, p0, Lcom/anagh/openliquid/internal/g1;->A:I

    .line 48
    .line 49
    sub-int/2addr v0, v2

    .line 50
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-gt v0, v5, :cond_1

    .line 55
    .line 56
    iget v0, p0, Lcom/anagh/openliquid/internal/g1;->B:I

    .line 57
    .line 58
    if-ne v4, v0, :cond_1

    .line 59
    .line 60
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/g1;->C:Z

    .line 61
    .line 62
    if-eq p1, v0, :cond_0

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    return v1

    .line 66
    :cond_1
    :goto_0
    return v3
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
