public class WasteSenseSegmentTree {

    static int[] tree;
    static int n;

    // Build Segment Tree
    static void build(int arr[], int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
        } else {

            int mid = (start + end) / 2;

            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    // Range Sum Query
    static int query(int node, int start, int end, int left, int right) {

        if (right < start || end < left)
            return 0;

        if (left <= start && end <= right)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, left, right)
                + query(2 * node + 1, mid + 1, end, left, right);
    }

    // Update Waste Value
    static void update(int node, int start, int end, int index, int value) {

        if (start == end) {
            tree[node] = value;
        } else {

            int mid = (start + end) / 2;

            if (index <= mid)
                update(2 * node, start, mid, index, value);
            else
                update(2 * node + 1, mid + 1, end, index, value);

            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    public static void main(String[] args) {

        int wasteData[] = {120, 180, 150, 210, 170};

        n = wasteData.length;

        tree = new int[4 * n];

        build(wasteData, 1, 0, n - 1);

        System.out.println("===== WasteSense Waste Analytics =====\n");

        System.out.println("Waste Generated in City Zones:");
        System.out.println("Zone 1 = 120 kg");
        System.out.println("Zone 2 = 180 kg");
        System.out.println("Zone 3 = 150 kg");
        System.out.println("Zone 4 = 210 kg");
        System.out.println("Zone 5 = 170 kg");

        System.out.println("\nRange Queries:");

        System.out.println(
                "Total Waste (Zone1 to Zone3) = "
                        + query(1, 0, n - 1, 0, 2)
                        + " kg");

        System.out.println(
                "Total Waste (Zone2 to Zone5) = "
                        + query(1, 0, n - 1, 1, 4)
                        + " kg");

        System.out.println("\nUpdating Zone 3 Waste to 200 kg...");

        update(1, 0, n - 1, 2, 200);

        System.out.println(
                "Updated Total Waste (Zone1 to Zone3) = "
                        + query(1, 0, n - 1, 0, 2)
                        + " kg");

        System.out.println("\nSegment Tree Analytics Completed Successfully");

        System.out.println("\nTime Complexity:");
        System.out.println("Build Tree = O(n)");
        System.out.println("Range Query = O(log n)");
        System.out.println("Update = O(log n)");
    }
}