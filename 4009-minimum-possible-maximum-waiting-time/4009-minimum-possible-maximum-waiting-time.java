class Solution {
    private static class State {
        final int f0, f1, b0, b1;

        State(int f0, int f1, int b0, int b1) {
            this.f0 = f0;
            this.f1 = f1;
            this.b0 = b0;
            this.b1 = b1;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof State)) return false;
            State s = (State) o;
            return f0 == s.f0 && f1 == s.f1 && b0 == s.b0 && b1 == s.b1;
        }

        @Override
        public int hashCode() {
            int h = f0;
            h = h * 31 + f1;
            h = h * 31 + b0;
            h = h * 31 + b1;
            return h;
        }
    }

    private static class Outcome {
        final int served;
        final int maxWait;

        Outcome(int served, int maxWait) {
            this.served = served;
            this.maxWait = maxWait;
        }
    }

    public int minMaxWaitingTime(int[] demand, int[] fuel) {
        int n = demand.length;
        Map<State, Outcome> dp = new HashMap<>();
        dp.put(new State(fuel[0], fuel[1], 0, 0), new Outcome(0, 0));

        int bestServed = 0;
        int bestMaxWait = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int req = demand[i];
            Map<State, Outcome> nextDp = new HashMap<>();

            for (Map.Entry<State, Outcome> entry : dp.entrySet()) {
                State s = entry.getKey();
                Outcome cur = entry.getValue();
                boolean canServe = false;

                // Option 1: Assign car i to dispenser 0
                if (s.f0 >= req) {
                    canServe = true;
                    int wait = s.b0;
                    int newMaxWait = Math.max(cur.maxWait, wait);
                    int newServed = cur.served + 1;
                    State nextState = new State(
                        s.f0 - req,
                        s.f1,
                        req,
                        Math.max(0, s.b1 - wait)
                    );
                    relax(nextDp, nextState, newServed, newMaxWait);
                }

                // Option 2: Assign car i to dispenser 1
                if (s.f1 >= req) {
                    canServe = true;
                    int wait = s.b1;
                    int newMaxWait = Math.max(cur.maxWait, wait);
                    int newServed = cur.served + 1;
                    State nextState = new State(
                        s.f0,
                        s.f1 - req,
                        Math.max(0, s.b0 - wait),
                        req
                    );
                    relax(nextDp, nextState, newServed, newMaxWait);
                }

                // Process terminates if neither dispenser can serve car i
                if (!canServe) {
                    if (cur.served > bestServed) {
                        bestServed = cur.served;
                        bestMaxWait = cur.maxWait;
                    } else if (cur.served == bestServed && cur.served > 0) {
                        bestMaxWait = Math.min(bestMaxWait, cur.maxWait);
                    }
                }
            }

            if (nextDp.isEmpty()) {
                break;
            }
            dp = nextDp;
        }

        for (Outcome out : dp.values()) {
            if (out.served > bestServed) {
                bestServed = out.served;
                bestMaxWait = out.maxWait;
            } else if (out.served == bestServed && out.served > 0) {
                bestMaxWait = Math.min(bestMaxWait, out.maxWait);
            }
        }

        return bestServed == 0 ? -1 : bestMaxWait;
    }

    private void relax(Map<State, Outcome> map, State key, int served, int maxWait) {
        Outcome existing = map.get(key);
        if (existing == null
                || served > existing.served
                || (served == existing.served && maxWait < existing.maxWait)) {
            map.put(key, new Outcome(served, maxWait));
        }
    }
}