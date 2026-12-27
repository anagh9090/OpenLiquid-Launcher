.class public final Lcom/google/android/renderscript/Range2d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final endX:I

.field private final endY:I

.field private final startX:I

.field private final startY:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, v0, v0, v0, v0}, Lcom/google/android/renderscript/Range2d;-><init>(IIII)V

    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/google/android/renderscript/Range2d;->startX:I

    .line 3
    iput p2, p0, Lcom/google/android/renderscript/Range2d;->endX:I

    .line 4
    iput p3, p0, Lcom/google/android/renderscript/Range2d;->startY:I

    .line 5
    iput p4, p0, Lcom/google/android/renderscript/Range2d;->endY:I

    return-void
.end method

.method public static synthetic copy$default(Lcom/google/android/renderscript/Range2d;IIIIILjava/lang/Object;)Lcom/google/android/renderscript/Range2d;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget p1, p0, Lcom/google/android/renderscript/Range2d;->startX:I

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget p2, p0, Lcom/google/android/renderscript/Range2d;->endX:I

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget p3, p0, Lcom/google/android/renderscript/Range2d;->startY:I

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget p4, p0, Lcom/google/android/renderscript/Range2d;->endY:I

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/renderscript/Range2d;->copy(IIII)Lcom/google/android/renderscript/Range2d;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()I
    .locals 1

    iget v0, p0, Lcom/google/android/renderscript/Range2d;->startX:I

    return v0
.end method

.method public final component2()I
    .locals 1

    iget v0, p0, Lcom/google/android/renderscript/Range2d;->endX:I

    return v0
.end method

.method public final component3()I
    .locals 1

    iget v0, p0, Lcom/google/android/renderscript/Range2d;->startY:I

    return v0
.end method

.method public final component4()I
    .locals 1

    iget v0, p0, Lcom/google/android/renderscript/Range2d;->endY:I

    return v0
.end method

.method public final copy(IIII)Lcom/google/android/renderscript/Range2d;
    .locals 1

    new-instance v0, Lcom/google/android/renderscript/Range2d;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/google/android/renderscript/Range2d;-><init>(IIII)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/google/android/renderscript/Range2d;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/google/android/renderscript/Range2d;

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->startX:I

    iget v3, p1, Lcom/google/android/renderscript/Range2d;->startX:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Lcom/google/android/renderscript/Range2d;->endX:I

    iget v3, p1, Lcom/google/android/renderscript/Range2d;->endX:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget v1, p0, Lcom/google/android/renderscript/Range2d;->startY:I

    iget v3, p1, Lcom/google/android/renderscript/Range2d;->startY:I

    if-eq v1, v3, :cond_4

    return v2

    :cond_4
    iget v1, p0, Lcom/google/android/renderscript/Range2d;->endY:I

    iget p1, p1, Lcom/google/android/renderscript/Range2d;->endY:I

    if-eq v1, p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getEndX()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/renderscript/Range2d;->endX:I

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

.method public final getEndY()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/renderscript/Range2d;->endY:I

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

.method public final getStartX()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/renderscript/Range2d;->startX:I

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

.method public final getStartY()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/renderscript/Range2d;->startY:I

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

.method public hashCode()I
    .locals 2

    iget v0, p0, Lcom/google/android/renderscript/Range2d;->startX:I

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->endX:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Lcom/google/android/renderscript/Range2d;->startY:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->endY:I

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Range2d(startX="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->startX:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", endX="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->endX:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", startY="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->startY:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", endY="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/google/android/renderscript/Range2d;->endY:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
