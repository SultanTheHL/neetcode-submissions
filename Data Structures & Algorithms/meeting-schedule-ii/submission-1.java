/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();
        if (n == 0) return 0;

        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            Interval meeting = intervals.get(i);
            starts[i] = meeting.start;
            ends[i] = meeting.end;
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int e = 0;
        int rooms = 0;
        for(int s = 0; s<starts.length; s++) {
            if(starts[s] < ends[e]) {
                rooms++;
            } else e++;
        }

        return rooms;
    }
}
