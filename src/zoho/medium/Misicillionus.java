package zoho.medium;

class Misicillionus {
}


//valid ip address
class  ValidIp{

    public boolean isValid(String s) {
        String[] parts = s.split("\\.");

        // Must be exactly 4 parts
        if (parts.length != 4) return false;

        for (String part : parts) {
            // Part must not be empty and must be digits only
            if (part.isEmpty() || !part.matches("\\d+")) return false;

            // Leading zero check
            if (part.length() > 1 && part.startsWith("0")) return false;

            // Parse and check range
            int num;
            try {
                num = Integer.parseInt(part);
            } catch (NumberFormatException e) {
                return false;
            }

            if (num < 0 || num > 255) return false;
        }

        return true;
    }
}
//gas Station
class GasStation {
    public int startStation(int[] gas, int[] cost) {
        int total = 0;
        for(int i = 0; i <gas.length; i++) {
            total += (gas[i] - cost[i]);
        }
        if(total < 0) {
            return -1;
        }
        int startIdx = 0;
        int tank = 0;
        for(int i = 0; i<gas.length; i++) {
            int currGas = gas[i] + tank;
            int currCost = cost[i];
            tank = currGas - currCost;
            if(tank<0) {
                tank = 0;
                startIdx = i+1;
            }
        }
        return startIdx;
    }
}
//the celebirity promblem
class CelebirityPromblem {
    public int celebrity(int mat[][]) {
        int[] knowMe = new int[mat.length];
        int[] iKnow = new int[mat.length];


        for(int i = 0; i<mat.length; i++) { 
            for(int j = 0; j<mat.length; j++) {
                if(mat[i][j] == 1 && i != j) {
                    knowMe[j]++;
                    iKnow[i]++;
                }
            }
        }

        for(int i = 0; i<mat.length; i++) {
            if(knowMe[i] == mat.length - 1 && iKnow[i] == 0) {
                return i;
            }
        }


        return -1;
    }
}