.class public final synthetic Lw3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic k:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lw3/c;->k:J

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 23

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Ljava/util/Map$Entry;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/util/Map$Entry;

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lw3/e;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lw3/e;

    .line 20
    .line 21
    iget-wide v2, v0, Lw3/e;->a:J

    .line 22
    .line 23
    iget-wide v4, v0, Lw3/e;->b:D

    .line 24
    .line 25
    const-wide/16 v6, 0x0

    .line 26
    .line 27
    const-wide/16 v8, 0x0

    .line 28
    .line 29
    move-object/from16 v12, p0

    .line 30
    .line 31
    iget-wide v10, v12, Lw3/c;->k:J

    .line 32
    .line 33
    invoke-static/range {v2 .. v11}, Lw3/g;->a(JDJJJ)D

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    move-wide/from16 v21, v10

    .line 38
    .line 39
    iget-wide v13, v1, Lw3/e;->a:J

    .line 40
    .line 41
    iget-wide v4, v1, Lw3/e;->b:D

    .line 42
    .line 43
    const-wide/16 v17, 0x0

    .line 44
    .line 45
    const-wide/16 v19, 0x0

    .line 46
    .line 47
    move-wide v15, v4

    .line 48
    invoke-static/range {v13 .. v22}, Lw3/g;->a(JDJJJ)D

    .line 49
    .line 50
    .line 51
    move-result-wide v4

    .line 52
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Double;->compare(DD)I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    if-eqz v2, :cond_0

    .line 57
    .line 58
    return v2

    .line 59
    :cond_0
    iget-wide v1, v1, Lw3/e;->a:J

    .line 60
    .line 61
    iget-wide v3, v0, Lw3/e;->a:J

    .line 62
    .line 63
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Long;->compare(JJ)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    return v0
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method
