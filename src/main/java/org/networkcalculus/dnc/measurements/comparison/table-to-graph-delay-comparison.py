import numpy as np
import matplotlib.pyplot as plt
import csv
import os
import glob

script_dir = os.path.dirname(os.path.abspath(__file__))
cmp_delay_dir = os.path.join(script_dir, "delay")

csv_files = sorted(glob.glob(os.path.join(cmp_delay_dir, "*.csv")))

if not csv_files:
    raise FileNotFoundError(f"No CSV files found in '{cmp_delay_dir}' directory")

old_avgs = []
new_avgs = []

for csv_file in csv_files:
    with open(csv_file, newline='') as f:
        reader = csv.reader(f)
        for row in reader:
            old_avgs.append(float(row[0]))
            new_avgs.append(float(row[1]))

networks = np.arange(1, len(old_avgs) + 1)
width = 0.35

plt.figure(figsize=(10, 6))
plt.bar(networks - width / 2, old_avgs, width, label='Old Implementation', color='#034a7d')
plt.bar(networks + width / 2, new_avgs, width, label='New Implementation', color='#048632')

plt.xlabel('Network')
plt.ylabel('Mean Delay [ms]')
plt.title('Delay Comparison: Old vs New Implementation')
plt.xticks(networks)
plt.legend()
plt.yscale('log')
plt.tight_layout()

plt.savefig("eval.svg", format="svg")
plt.show()