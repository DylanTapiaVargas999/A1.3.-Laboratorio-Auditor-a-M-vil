package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class RunGroup {
    public static int index;
    int direction;
    WidgetRun firstRun;
    int groupIndex;
    WidgetRun lastRun;
    public int position = 0;
    public boolean dual = false;
    ArrayList runs = new ArrayList();

    public RunGroup(WidgetRun widgetRun, int i) {
        this.firstRun = null;
        this.lastRun = null;
        int i2 = index;
        this.groupIndex = i2;
        index = i2 + 1;
        this.firstRun = widgetRun;
        this.lastRun = widgetRun;
        this.direction = i;
    }

    private long traverseEnd(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.run;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.dependencies.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.dependencies.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.run != widgetRun) {
                    j2 = Math.min(j2, traverseEnd(dependencyNode2, dependencyNode2.margin + j));
                }
            }
        }
        if (dependencyNode == widgetRun.end) {
            long wrapDimension = j - widgetRun.getWrapDimension();
            return Math.min(Math.min(j2, traverseEnd(widgetRun.start, wrapDimension)), wrapDimension - widgetRun.start.margin);
        }
        return j2;
    }

    private long traverseStart(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.run;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.dependencies.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.dependencies.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.run != widgetRun) {
                    j2 = Math.max(j2, traverseStart(dependencyNode2, dependencyNode2.margin + j));
                }
            }
        }
        if (dependencyNode == widgetRun.start) {
            long wrapDimension = j + widgetRun.getWrapDimension();
            return Math.max(Math.max(j2, traverseStart(widgetRun.end, wrapDimension)), wrapDimension - widgetRun.end.margin);
        }
        return j2;
    }

    public void add(WidgetRun widgetRun) {
        this.runs.add(widgetRun);
        this.lastRun = widgetRun;
    }

    public long computeWrapSize(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        long wrapDimension;
        WidgetRun widgetRun;
        long j;
        long j2;
        WidgetRun widgetRun2 = this.firstRun;
        if (widgetRun2 instanceof ChainRun) {
            if (((ChainRun) widgetRun2).orientation != i) {
                return 0L;
            }
        } else if (i == 0) {
            if (!(widgetRun2 instanceof HorizontalWidgetRun)) {
                return 0L;
            }
        } else if (!(widgetRun2 instanceof VerticalWidgetRun)) {
            return 0L;
        }
        DependencyNode dependencyNode = (i == 0 ? constraintWidgetContainer.horizontalRun : constraintWidgetContainer.verticalRun).start;
        DependencyNode dependencyNode2 = (i == 0 ? constraintWidgetContainer.horizontalRun : constraintWidgetContainer.verticalRun).end;
        boolean contains = widgetRun2.start.targets.contains(dependencyNode);
        boolean contains2 = this.firstRun.end.targets.contains(dependencyNode2);
        long wrapDimension2 = this.firstRun.getWrapDimension();
        if (!contains || !contains2) {
            if (contains) {
                DependencyNode dependencyNode3 = this.firstRun.start;
                j2 = traverseStart(dependencyNode3, dependencyNode3.margin);
                j = this.firstRun.start.margin + wrapDimension2;
            } else if (contains2) {
                DependencyNode dependencyNode4 = this.firstRun.end;
                long traverseEnd = traverseEnd(dependencyNode4, dependencyNode4.margin);
                j = (-this.firstRun.end.margin) + wrapDimension2;
                j2 = -traverseEnd;
            } else {
                WidgetRun widgetRun3 = this.firstRun;
                wrapDimension = widgetRun3.start.margin + widgetRun3.getWrapDimension();
                widgetRun = this.firstRun;
            }
            return Math.max(j2, j);
        }
        long traverseStart = traverseStart(this.firstRun.start, 0L);
        long traverseEnd2 = traverseEnd(this.firstRun.end, 0L);
        long j3 = traverseStart - wrapDimension2;
        WidgetRun widgetRun4 = this.firstRun;
        int i2 = widgetRun4.end.margin;
        if (j3 >= (-i2)) {
            j3 += i2;
        }
        int i3 = widgetRun4.start.margin;
        long j4 = ((-traverseEnd2) - wrapDimension2) - i3;
        if (j4 >= i3) {
            j4 -= i3;
        }
        float biasPercent = widgetRun4.widget.getBiasPercent(i);
        float f = (float) (biasPercent > 0.0f ? (((float) j4) / biasPercent) + (((float) j3) / (1.0f - biasPercent)) : 0L);
        long j5 = (f * biasPercent) + 0.5f + wrapDimension2 + (f * (1.0f - biasPercent)) + 0.5f;
        widgetRun = this.firstRun;
        wrapDimension = widgetRun.start.margin + j5;
        return wrapDimension - widgetRun.end.margin;
    }
}
