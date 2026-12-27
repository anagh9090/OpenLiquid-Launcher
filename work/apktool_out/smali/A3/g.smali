.class public final LA3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Interpolator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LA3/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getInterpolation(F)F
    .locals 4

    .line 1
    iget v0, p0, LA3/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    .line 8
    sub-float/2addr p1, v0

    .line 9
    mul-float v1, p1, p1

    .line 10
    .line 11
    mul-float v1, v1, p1

    .line 12
    .line 13
    mul-float v1, v1, p1

    .line 14
    .line 15
    mul-float v1, v1, p1

    .line 16
    .line 17
    add-float/2addr v1, v0

    .line 18
    return v1

    .line 19
    :pswitch_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 20
    .line 21
    sub-float/2addr p1, v0

    .line 22
    mul-float v1, p1, p1

    .line 23
    .line 24
    mul-float v1, v1, p1

    .line 25
    .line 26
    mul-float v1, v1, p1

    .line 27
    .line 28
    mul-float v1, v1, p1

    .line 29
    .line 30
    add-float/2addr v1, v0

    .line 31
    return v1

    .line 32
    :pswitch_1
    mul-float v0, p1, p1

    .line 33
    .line 34
    mul-float v0, v0, p1

    .line 35
    .line 36
    mul-float v0, v0, p1

    .line 37
    .line 38
    mul-float v0, v0, p1

    .line 39
    .line 40
    return v0

    .line 41
    :pswitch_2
    const/high16 v0, 0x3f800000    # 1.0f

    .line 42
    .line 43
    sub-float/2addr p1, v0

    .line 44
    mul-float v1, p1, p1

    .line 45
    .line 46
    mul-float v1, v1, p1

    .line 47
    .line 48
    mul-float v1, v1, p1

    .line 49
    .line 50
    mul-float v1, v1, p1

    .line 51
    .line 52
    add-float/2addr v1, v0

    .line 53
    return v1

    .line 54
    :pswitch_3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 55
    .line 56
    sub-float/2addr p1, v0

    .line 57
    mul-float v1, p1, p1

    .line 58
    .line 59
    mul-float v1, v1, p1

    .line 60
    .line 61
    mul-float v1, v1, p1

    .line 62
    .line 63
    mul-float v1, v1, p1

    .line 64
    .line 65
    add-float/2addr v1, v0

    .line 66
    return v1

    .line 67
    :pswitch_4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 68
    .line 69
    sub-float/2addr v0, p1

    .line 70
    float-to-double v0, v0

    .line 71
    const-wide/high16 v2, 0x4010000000000000L    # 4.0

    .line 72
    .line 73
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 78
    .line 79
    sub-double/2addr v2, v0

    .line 80
    double-to-float p1, v2

    .line 81
    return p1

    .line 82
    :pswitch_5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 83
    .line 84
    sub-float/2addr p1, v0

    .line 85
    mul-float v1, p1, p1

    .line 86
    .line 87
    mul-float v1, v1, p1

    .line 88
    .line 89
    mul-float v1, v1, p1

    .line 90
    .line 91
    mul-float v1, v1, p1

    .line 92
    .line 93
    add-float/2addr v1, v0

    .line 94
    return v1

    .line 95
    :pswitch_6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 96
    .line 97
    sub-float/2addr p1, v0

    .line 98
    mul-float v1, p1, p1

    .line 99
    .line 100
    mul-float v1, v1, p1

    .line 101
    .line 102
    mul-float v1, v1, p1

    .line 103
    .line 104
    mul-float v1, v1, p1

    .line 105
    .line 106
    add-float/2addr v1, v0

    .line 107
    return v1

    .line 108
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
